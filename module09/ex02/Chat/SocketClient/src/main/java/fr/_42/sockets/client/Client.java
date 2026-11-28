package fr._42.sockets.client;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

public class Client {

    private final int port;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final BlockingQueue<JsonNode> responses = new LinkedBlockingQueue<>();
    private BufferedReader reader;
    private BufferedWriter writer;
    private Scanner input;
    private Long currentUserId;
    private Long currentRoomId;
    private volatile boolean clientClosing;

    public Client(int port) {
        this.port = port;
    }

    public void start() {
        try (Socket socket = new Socket("127.0.0.1", port);
             BufferedReader socketReader = new BufferedReader(
                     new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             BufferedWriter socketWriter = new BufferedWriter(
                     new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8));
             Scanner scanner = new Scanner(System.in)) {
            reader = socketReader;
            writer = socketWriter;
            input = scanner;
            Thread receiver = new Thread(this::receiveResponses, "chat-server-listener");
            receiver.setDaemon(true);
            receiver.start();
            JsonNode greeting = readResponse();
            if (greeting == null) {
                throw new IOException("Server closed the connection before sending a greeting.");
            }
            printMessage(greeting);
            authenticationMenu();
        } catch (IOException e) {
            System.err.println("Connection failed: " + e.getMessage());
        }
    }

    private void authenticationMenu() throws IOException {
        while (true) {
            System.out.println("1. Sign in\n2. Sign up\n3. Exit");
            String choice = prompt("> ");
            if ("1".equals(choice)) {
                ObjectNode request = command("SIGN_IN");
                request.put("username", prompt("Enter username:\n> "));
                request.put("password", prompt("Enter password:\n> "));
                ObjectNode response = sendAndRead(request);
                printMessage(response);
                if ("AUTHENTICATED".equals(type(response))) {
                    currentUserId = response.path("userId").asLong();
                    if (response.has("roomId")) {
                        enterRoom(response);
                    }
                    roomMenu();
                    return;
                }
            } else if ("2".equals(choice)) {
                ObjectNode request = command("SIGN_UP");
                request.put("username", prompt("Enter username:\n> "));
                request.put("password", prompt("Enter password:\n> "));
                printMessage(sendAndRead(request));
            } else if ("3".equals(choice)) {
                printMessage(sendAndRead(command("EXIT")));
                return;
            } else {
                System.out.println("Choose 1, 2, or 3.");
            }
        }
    }

    private void roomMenu() throws IOException {
        while (true) {
            System.out.println("1. Create room\n2. Choose room\n3. Exit");
            String choice = prompt("> ");
            if ("1".equals(choice)) {
                ObjectNode request = command("CREATE_ROOM");
                request.put("roomName", prompt("Enter room name:\n> "));
                ObjectNode response = sendAndRead(request);
                printMessage(response);
                if ("ROOM_JOINED".equals(type(response))) {
                    enterRoom(response);
                }
            } else if ("2".equals(choice)) {
                ObjectNode listResponse = sendAndRead(command("LIST_ROOMS"));
                if ("ERROR".equals(type(listResponse))) {
                    printMessage(listResponse);
                    continue;
                }
                printRooms(listResponse);
                JsonNode rooms = listResponse.path("rooms");
                if (!rooms.isArray() || rooms.isEmpty()) {
                    continue;
                }
                String selection = prompt("Choose room number (0 to go back):\n> ");
                if ("0".equals(selection)) {
                    continue;
                }
                try {
                    int index = Integer.parseInt(selection) - 1;
                    if (index < 0 || index >= rooms.size()) {
                        System.out.println("Invalid room number.");
                        continue;
                    }
                    ObjectNode request = command("JOIN_ROOM");
                    request.put("roomId", rooms.get(index).path("id").asLong());
                    ObjectNode response = sendAndRead(request);
                    printMessage(response);
                    if ("ROOM_JOINED".equals(type(response))) {
                        enterRoom(response);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Enter a room number.");
                }
            } else if ("3".equals(choice)) {
                printMessage(sendAndRead(command("EXIT")));
                return;
            } else {
                System.out.println("Choose 1, 2, or 3.");
            }
        }
    }

    private void enterRoom(ObjectNode joined) throws IOException {
        currentRoomId = joined.path("roomId").asLong();
        System.out.println(joined.path("roomName").asText() + " ---");
        JsonNode history = joined.path("messages");
        if (history.isArray()) {
            for (JsonNode message : history) {
                printChatMessage(message);
            }
        }

        Thread listener = new Thread(() -> {
            try {
                JsonNode event;
                while ((event = readResponse()) != null) {
                    String eventType = type(event);
                    if ("CHAT_MESSAGE".equals(eventType)) {
                        printChatMessage(event);
                    } else {
                        printMessage(event);
                    }
                    if ("ROOM_LEFT".equals(eventType) || "EXITED".equals(eventType)) {
                        break;
                    }
                }
            } catch (IOException e) {
                System.err.println("Connection lost: " + e.getMessage());
            }
        }, "chat-room-listener");
        listener.start();

        while (true) {
            String text = prompt("> ");
            ObjectNode request;
            if ("Exit".equalsIgnoreCase(text)) {
                request = command("LEAVE_ROOM");
                send(request);
                listenerJoin(listener);
                currentRoomId = null;
                return;
            }
            if (text.isBlank()) {
                continue;
            }
            request = command("SEND_MESSAGE");
            request.put("message", text);
            request.put("fromId", currentUserId);
            request.put("roomId", currentRoomId);
            send(request);
        }
    }

    private void listenerJoin(Thread listener) throws IOException {
        try {
            listener.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IOException("Interrupted while waiting for the room to close.", e);
        }
    }

    private ObjectNode sendAndRead(ObjectNode request) throws IOException {
        send(request);
        JsonNode response = readResponse();
        if (response == null || !response.isObject()) {
            throw new IOException("Server closed the connection without a response.");
        }
        return (ObjectNode) response;
    }

    private void send(ObjectNode request) throws IOException {
        if ("EXIT".equals(type(request))) {
            clientClosing = true;
        }
        writer.write(objectMapper.writeValueAsString(request));
        writer.newLine();
        writer.flush();
    }

    private JsonNode readResponse() throws IOException {
        try {
            return responses.take();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IOException("Interrupted while waiting for a server response.", e);
        }
    }

    private void receiveResponses() {
        try {
            String line;
            while ((line = reader.readLine()) != null) {
                JsonNode response = objectMapper.readTree(line);
                if ("SERVER_STOPPED".equals(type(response))) {
                    printMessage(response);
                    System.exit(0);
                }
                responses.put(response);
            }
            if (!clientClosing) {
                System.err.println("The server is stopped.");
                System.exit(0);
            }
        } catch (IOException e) {
            if (!clientClosing) {
                System.err.println("Connection lost: " + e.getMessage());
                System.exit(1);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private ObjectNode command(String value) {
        ObjectNode request = objectMapper.createObjectNode();
        request.put("command", value);
        return request;
    }

    private String type(JsonNode response) {
        return response.path("type").asText();
    }

    private void printMessage(JsonNode response) {
        String message = response.path("message").asText();
        if (!message.isBlank()) {
            System.out.println(message);
        }
    }

    private void printRooms(JsonNode response) {
        System.out.println(response.path("message").asText("Rooms:"));
        JsonNode rooms = response.path("rooms");
        if (!rooms.isArray() || rooms.isEmpty()) {
            System.out.println("No rooms available.");
            return;
        }
        for (int i = 0; i < rooms.size(); i++) {
            System.out.println((i + 1) + ". " + rooms.get(i).path("name").asText());
        }
    }

    private void printChatMessage(JsonNode message) {
        System.out.println(message.path("from").asText("Unknown") + ": "
                + message.path("message").asText());
    }

    private String prompt(String message) {
        System.out.print(message);
        return input.nextLine();
    }
}
