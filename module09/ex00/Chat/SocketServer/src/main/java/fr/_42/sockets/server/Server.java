package fr._42.sockets.server;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.ServerSocket;
import java.net.Socket;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import fr._42.sockets.config.SocketsApplicationConfig;
import fr._42.sockets.services.UsersService;
import fr._42.sockets.services.UsersServiceImpl;

public class Server {

    private final int PORT;
    private final ApplicationContext CONTEXT;
    private UsersService usersService;

    public Server(int port) {
        this.PORT = port;
        CONTEXT = new AnnotationConfigApplicationContext(SocketsApplicationConfig.class);
        usersService = CONTEXT.getBean(UsersServiceImpl.class);
    }

    public void start() {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            try (Socket client = serverSocket.accept()) {
                try (BufferedReader reader = new BufferedReader(new InputStreamReader(client.getInputStream()))) {
                    try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(client.getOutputStream()))) {
                        writer.write("Hello from Server!\n");
                        writer.flush();
                        String command = reader.readLine();
                        if (command.equalsIgnoreCase("signUp")) {
                            writer.write("Enter username:\n");
                            writer.flush();
                            String name = reader.readLine();
                            writer.write("Enter password:\n");
                            writer.flush();
                            String pass = reader.readLine();
                            writer.write("Successful!\n");
                            writer.flush();
                            usersService.signUp(name, pass);
                        }
                    }
                }
            }
        } catch (IOException e) {
            System.err.println(e);
        }
    }
}
