package fr._42.sockets.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.fasterxml.jackson.databind.JsonNode;

import fr._42.sockets.config.SocketsApplicationConfig;
import fr._42.sockets.repositories.MessagesRepositoryImpl;
import fr._42.sockets.repositories.RoomsRepositoryImpl;
import fr._42.sockets.repositories.UsersRepository;
import fr._42.sockets.repositories.UsersRepositoryImpl;
import fr._42.sockets.services.UsersService;
import fr._42.sockets.services.UsersServiceImpl;

public class Server {

    private final int port;
    private final AnnotationConfigApplicationContext context;
    private final UsersService usersService;
    private final MessagesRepositoryImpl messagesRepository;
    private final RoomsRepositoryImpl roomsRepository;
    private final UsersRepository usersRepository;
    private final Set<ClientHandler> clients = ConcurrentHashMap.newKeySet();
    private final ConcurrentMap<Long, Set<ClientHandler>> roomClients = new ConcurrentHashMap<>();
    private final Object lifecycleLock = new Object();
    private final AtomicBoolean stopping = new AtomicBoolean();
    private volatile ServerSocket serverSocket;

    public Server(int port) {
        this.port = port;
        context = new AnnotationConfigApplicationContext(SocketsApplicationConfig.class);
        usersService = context.getBean(UsersServiceImpl.class);
        messagesRepository = context.getBean(MessagesRepositoryImpl.class);
        roomsRepository = context.getBean(RoomsRepositoryImpl.class);
        usersRepository = context.getBean(UsersRepositoryImpl.class);
    }

    public void start() {
        try {
            serverSocket = new ServerSocket(port);
            Runtime.getRuntime().addShutdownHook(
                    new Thread(this::stop, "chat-server-shutdown"));
            while (!stopping.get()) {
                Socket client = serverSocket.accept();
                try {
                    ClientHandler handler = new ClientHandler(client, this);
                    if (!registerClient(handler)) {
                        handler.stopFromServer();
                        continue;
                    }
                    Thread thread = new Thread(handler, "chat-client-" + client.getPort());
                    thread.start();
                } catch (IOException e) {
                    client.close();
                    System.err.println("Could not initialize client connection: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            if (!stopping.get()) {
                System.err.println("Server stopped: " + e.getMessage());
            }
        } finally {
            stop();
            context.close();
        }
    }

    private void stop() {
        Set<ClientHandler> connectedClients;
        synchronized (lifecycleLock) {
            if (!stopping.compareAndSet(false, true)) {
                return;
            }
            connectedClients = Set.copyOf(clients);
        }
        for (ClientHandler handler : connectedClients) {
            handler.stopFromServer();
        }
        roomClients.clear();
        ServerSocket listeningSocket = serverSocket;
        if (listeningSocket != null && !listeningSocket.isClosed()) {
            try {
                listeningSocket.close();
            } catch (IOException e) {
                System.err.println("Could not close server socket: " + e.getMessage());
            }
        }
    }

    protected UsersService getUsersService() {
        return usersService;
    }

    protected MessagesRepositoryImpl getMessagesRepositoryImpl() {
        return messagesRepository;
    }

    protected RoomsRepositoryImpl getRoomsRepository() {
        return roomsRepository;
    }

    protected UsersRepository getUsersRepository() {
        return usersRepository;
    }

    private boolean registerClient(ClientHandler handler) {
        synchronized (lifecycleLock) {
            if (stopping.get()) {
                return false;
            }
            return clients.add(handler);
        }
    }

    protected void removeClient(ClientHandler handler) {
        clients.remove(handler);
    }

    protected void addClient(ClientHandler handler, Long roomId) {
        roomClients.compute(roomId, (ignored, members) -> {
            Set<ClientHandler> roomMembers = members == null
                    ? ConcurrentHashMap.newKeySet() : members;
            roomMembers.add(handler);
            return roomMembers;
        });
    }

    protected void removeClient(ClientHandler handler, Long roomId) {
        if (roomId == null) {
            return;
        }
        roomClients.computeIfPresent(roomId, (ignored, members) -> {
            members.remove(handler);
            return members.isEmpty() ? null : members;
        });
    }

    protected void broadcast(Long roomId, JsonNode message) {
        Set<ClientHandler> members = roomClients.get(roomId);
        if (members == null) {
            return;
        }
        for (ClientHandler handler : members) {
            try {
                handler.writeJson(message);
            } catch (IllegalStateException e) {
                System.err.println("Could not deliver room message: " + e.getMessage());
                removeClient(handler, roomId);
            }
        }
    }
}
