package fr._42.sockets.server;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

import org.springframework.dao.DuplicateKeyException;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import fr._42.sockets.models.Message;
import fr._42.sockets.models.Room;
import fr._42.sockets.models.User;

public class ClientHandler implements Runnable {

    private static final int HISTORY_LIMIT = 30;
    private static final DateTimeFormatter DATE_FORMAT
            = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    private final Server server;
    private final Socket client;
    private final BufferedWriter writer;
    private final BufferedReader reader;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private User clientUser;
    private volatile Long currentRoomId;

    public ClientHandler(Socket client, Server server) throws IOException {
        this.server = server;
        this.client = client;
        this.reader = new BufferedReader(
                new InputStreamReader(client.getInputStream(), StandardCharsets.UTF_8));
        this.writer = new BufferedWriter(
                new OutputStreamWriter(client.getOutputStream(), StandardCharsets.UTF_8));
    }

    @Override
    public void run() {
        try {
            ObjectNode greeting = response("GREETING", "Hello from Server!");
            writeJson(greeting);
            while (clientUser == null && !client.isClosed()) {
                JsonNode request = readRequest();
                if (request == null) {
                    return;
                }
                try {
                    authenticate(request);
                } catch (RuntimeException e) {
                    System.err.println("Authentication request failed: " + e.getMessage());
                    sendError("The authentication request could not be completed.");
                }
            }
            while (!client.isClosed()) {
                JsonNode request = readRequest();
                if (request == null) {
                    break;
                }
                try {
                    if (handleRequest(request)) {
                        break;
                    }
                } catch (RuntimeException e) {
                    System.err.println("Room request failed: " + e.getMessage());
                    sendError("The request could not be completed.");
                }
            }
        } catch (IOException e) {
            if (!client.isClosed()) {
                System.err.println("Client connection failed: " + e.getMessage());
            }
        } finally {
            server.removeClient(this, currentRoomId);
            server.removeClient(this);
            try {
                client.close();
            } catch (IOException e) {
                System.err.println("Could not close client socket: " + e.getMessage());
            }
        }
    }

    public synchronized void writeJson(JsonNode response) {
        try {
            writer.write(objectMapper.writeValueAsString(response));
            writer.newLine();
            writer.flush();
        } catch (IOException e) {
            throw new IllegalStateException("Could not send response to client", e);
        }
    }

    public void stopFromServer() {
        try {
            writeJson(response("SERVER_STOPPED", "The server is stopped."));
        } catch (IllegalStateException e) {
            System.err.println("Could not notify client about server shutdown: " + e.getMessage());
        } finally {
            close();
        }
    }

    private JsonNode readRequest() throws IOException {
        String line = reader.readLine();
        if (line == null) {
            return null;
        }
        JsonNode request = objectMapper.readTree(line);
        if (request == null || !request.isObject()) {
            sendError("Each request must be a JSON object.");
            return objectMapper.createObjectNode();
        }
        return request;
    }

    private void authenticate(JsonNode request) {
        String command = text(request, "command");
        if ("SIGN_UP".equals(command)) {
            String username = text(request, "username").strip();
            String password = text(request, "password").strip();
            if (username.isBlank() || password.isBlank()) {
                sendError("Username and password are required.");
                return;
            }
            try {
                String result = server.getUsersService().signUp(username, password);
                writeJson(response("SIGN_UP", result));
            } catch (DuplicateKeyException e) {
                sendError("That username already exists.");
            }
        } else if ("SIGN_IN".equals(command)) {
            String username = text(request, "username").strip();
            String password = text(request, "password").strip();
            clientUser = server.getUsersService().signIn(username, password);
            if (clientUser == null) {
                sendError("Authentication failed. Check your username and password.");
                return;
            }
            ObjectNode authenticated = response("AUTHENTICATED", "Signed in as "
                    + clientUser.getUsername() + ".");
            authenticated.put("userId", clientUser.getId());
            server.getRoomsRepository().findLastVisitedRoom(clientUser.getId())
                    .ifPresent(room -> {
                        server.getRoomsRepository().join(room.getId(), clientUser.getId());
                        enterRoom(room, authenticated);
                    });
            if (!authenticated.has("roomId")) {
                writeJson(authenticated);
            }
        } else if ("EXIT".equals(command)) {
            writeJson(response("EXITED", "Goodbye."));
            close();
        } else {
            sendError("Choose SIGN_IN, SIGN_UP, or EXIT.");
        }
    }

    private boolean handleRequest(JsonNode request) {
        String command = text(request, "command");
        switch (command) {
            case "LIST_ROOMS" ->
                listRooms();
            case "CREATE_ROOM" ->
                createRoom(text(request, "roomName"));
            case "JOIN_ROOM" ->
                joinRoom(request);
            case "LEAVE_ROOM" ->
                leaveRoom();
            case "SEND_MESSAGE" ->
                sendMessage(request);
            case "EXIT" -> {
                writeJson(response("EXITED", "Goodbye."));
                return true;
            }
            default ->
                sendError("Unknown command.");
        }
        return false;
    }

    private void listRooms() {
        ObjectNode response = response("ROOM_LIST", "Rooms:");
        ArrayNode rooms = response.putArray("rooms");
        for (Room room : server.getRoomsRepository().findAll()) {
            ObjectNode item = rooms.addObject();
            item.put("id", room.getId());
            item.put("name", room.getName());
        }
        writeJson(response);
    }

    private void createRoom(String name) {
        String roomName = name.trim();
        if (roomName.isBlank() || roomName.length() > 100) {
            sendError("Room name must contain 1 to 100 characters.");
            return;
        }
        try {
            Room room = server.getRoomsRepository().create(roomName, clientUser.getId());
            enterRoom(room, response("ROOM_JOINED", "Created room " + room.getName() + "."));
        } catch (DuplicateKeyException e) {
            sendError("A room with that name already exists.");
        }
    }

    private void joinRoom(JsonNode request) {
        JsonNode roomIdNode = request.get("roomId");
        if (roomIdNode == null || !roomIdNode.canConvertToLong()) {
            sendError("A valid roomId is required.");
            return;
        }
        Optional.of(server.getRoomsRepository().findById(roomIdNode.longValue())).ifPresentOrElse(
                room -> {
                    if (currentRoomId != null) {
                        server.getRoomsRepository().leave(currentRoomId, clientUser.getId());
                        server.removeClient(this, currentRoomId);
                    }
                    server.getRoomsRepository().join(room.getId(), clientUser.getId());
                    enterRoom(room, response("ROOM_JOINED", "Joined room " + room.getName() + "."));
                },
                () -> sendError("That room does not exist."));
    }

    private void enterRoom(Room room, ObjectNode response) {
        currentRoomId = room.getId();
        server.addClient(this, room.getId());
        response.put("roomId", room.getId());
        response.put("roomName", room.getName());
        addHistory(response, room.getId());
        writeJson(response);
    }

    private void leaveRoom() {
        if (currentRoomId == null) {
            sendError("You are not in a room.");
            return;
        }
        Long roomId = currentRoomId;
        currentRoomId = null;
        server.removeClient(this, roomId);
        server.getRoomsRepository().leave(roomId, clientUser.getId());
        writeJson(response("ROOM_LEFT", "You have left the chat."));
    }

    private void sendMessage(JsonNode request) {
        if (currentRoomId == null) {
            sendError("Join a room before sending messages.");
            return;
        }
        JsonNode requestedRoomId = request.get("roomId");
        if (requestedRoomId == null || !requestedRoomId.canConvertToLong()
                || requestedRoomId.longValue() != currentRoomId) {
            sendError("The message room does not match your current room.");
            return;
        }
        String text = text(request, "message").trim();
        if (text.isBlank()) {
            sendError("Message cannot be empty.");
            return;
        }
        Long roomId = currentRoomId;
        Message message = new Message();
        message.setSender(clientUser.getId());
        message.setRoomId(roomId);
        message.setText(text);
        server.getMessagesRepositoryImpl().save(message);
        ObjectNode event = response("CHAT_MESSAGE", "");
        event.put("fromId", clientUser.getId());
        event.put("from", clientUser.getUsername());
        event.put("roomId", roomId);
        event.put("message", text);
        event.put("date", java.time.LocalDateTime.now().format(DATE_FORMAT));
        server.broadcast(roomId, event);
    }

    private void addHistory(ObjectNode response, Long roomId) {
        ArrayNode history = response.putArray("messages");
        List<Message> messages = server.getMessagesRepositoryImpl()
                .findRecentByRoom(roomId, HISTORY_LIMIT);
        for (Message message : messages) {
            User sender = server.getUsersRepository().findById(message.getSender());
            ObjectNode item = history.addObject();
            item.put("fromId", message.getSender());
            item.put("from", sender == null ? "Unknown" : sender.getUsername());
            item.put("roomId", roomId);
            item.put("message", message.getText());
            if (message.getDate() != null) {
                item.put("date", message.getDate().format(DATE_FORMAT));
            }
        }
    }

    private String text(JsonNode request, String field) {
        JsonNode value = request.get(field);
        return value != null && value.isTextual() ? value.textValue() : "";
    }

    private ObjectNode response(String type, String message) {
        ObjectNode response = objectMapper.createObjectNode();
        response.put("type", type);
        response.put("message", message);
        return response;
    }

    private void sendError(String message) {
        writeJson(response("ERROR", message));
    }

    private void close() {
        try {
            client.close();
        } catch (IOException e) {
            System.err.println("Could not close client socket: " + e.getMessage());
        }
    }
}
