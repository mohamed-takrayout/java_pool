package fr._42.sockets.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import fr._42.sockets.config.SocketsApplicationConfig;
import fr._42.sockets.models.User;
import fr._42.sockets.repositories.MessagesRepositoryImpl;
import fr._42.sockets.services.UsersService;
import fr._42.sockets.services.UsersServiceImpl;

public class Server {

    private final int PORT;
    private final ApplicationContext CONTEXT;
    private final UsersService usersService;
    private final MessagesRepositoryImpl messagesRepositoryImpl;
    private final ConcurrentMap<ClientHandler, User> CLIENTS = new ConcurrentHashMap<>();

    public Server(int port) {
        this.PORT = port;
        CONTEXT = new AnnotationConfigApplicationContext(SocketsApplicationConfig.class);
        usersService = CONTEXT.getBean(UsersServiceImpl.class);
        messagesRepositoryImpl = CONTEXT.getBean(MessagesRepositoryImpl.class);
    }

    public void start() {
        Socket client = null;
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            while (true) {
                client = serverSocket.accept();
                ClientHandler clientHandler = new ClientHandler(client, this);
                new Thread(clientHandler).start();
            }
        } catch (IOException e) {
            System.err.println(e);
        } finally {
            cleanClients();
        }
    }

    private void cleanClients() {
        for (ClientHandler client : CLIENTS.keySet()) {
            client.closeClientConnection();
        }
        CLIENTS.clear();
    }

    protected UsersService getUsersService() {
        return this.usersService;
    }

    protected MessagesRepositoryImpl getMessagesRepositoryImpl() {
        return this.messagesRepositoryImpl;
    }

    protected ConcurrentMap<ClientHandler, User> getClients() {
        return this.CLIENTS;
    }

    protected void sendMessageToAllClients(String text) {
        for (ClientHandler clientHandler : CLIENTS.keySet()) {
            if (clientHandler.isAuthenticated()) {
                clientHandler.sendMessage(text);
            }
        }
    }

}
