package fr._42.sockets.server;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.util.Scanner;

import fr._42.sockets.models.Message;
import fr._42.sockets.models.User;

public class ClientHandler implements Runnable {

    private Server server;
    private Socket client;
    private BufferedWriter writer;
    private Scanner reader;
    User clientUser = null;
    private boolean isAuthenticated = false;

    public ClientHandler(Socket client, Server server) {
        this.server = server;
        this.client = client;
        try {
            this.reader = new Scanner(client.getInputStream());
            this.writer = new BufferedWriter(new OutputStreamWriter(client.getOutputStream()));
        } catch (IOException ex) {

        }
    }

    public boolean isAuthenticated() {
        return this.isAuthenticated;
    }

    private void authenticate(String command) throws IOException {
        if (command.equalsIgnoreCase("signUp")) {
            signUp();
        } else if (command.equalsIgnoreCase("signIn")) {
            clientUser = signIn();
            if (clientUser != null) {
                isAuthenticated = true;
            } else {
                sendCommand("Error : Authentication failed, if you don't have accout please singUp first");
                sendCommand("Exit");
            }
        } else if (command.equalsIgnoreCase("Exit")) {
            sendCommand("You have left the chat.");
            sendCommand("Exit");
            closeClientConnection();
        } else {
            if (!isAuthenticated() && !command.equalsIgnoreCase("exit")) {
                sendCommand("You are not authenticated");
                sendCommand("Available commands are :");
                sendCommand("\tsignUp : to create account");
                sendCommand("\tsignIn : to log into your account");
            }
        }
    }

    @Override
    public void run() {
        try {
            sendCommand("Hello from Server!");
            while (!isAuthenticated() && !client.isClosed()) {
                if (reader.hasNext()) {
                    String command = reader.nextLine();
                    command = command.trim();
                    if (command == null || command.isBlank()) {
                        continue;
                    }
                    authenticate(command);
                }
            }
            if (client.isClosed()) {
                return;
            }
            sendCommand("Start messaging");
            server.getClients().put(this, clientUser);
            while (true) {
                try {
                    String text = reader.nextLine();
                    if (text.equalsIgnoreCase("Exit") && isAuthenticated()) {
                        sendCommand("You have left the chat.");
                        sendCommand("Exit");
                        closeClientConnection();
                        break;
                    }
                    if (text.isBlank()) {
                        continue;
                    }
                    Message message = new Message(clientUser.getId(), text);
                    server.getMessagesRepositoryImpl().save(message);
                    server.sendMessageToAllClients(clientUser.getUsername() + ": " + text);
                } catch (Exception e) {
                    break;
                }
            }
        } catch (IOException ex) {
        } finally {
            server.getClients().remove(this);
        }
    }

    public void closeClientConnection() {
        server.getClients().remove(this);
        try {
            if (this.client != null && !this.client.isClosed()) {
                this.client.close();
            }
        } catch (IOException ex) {
        }
    }

    private void signUp() throws IOException {
        String name;
        do {
            sendCommand("Enter username:");
            name = reader.nextLine();
        } while (name == null || name.isBlank());
        String password;
        do {
            sendCommand("Enter password:");
            password = reader.nextLine();
        } while (password == null || password.isBlank());
        if (server.getUsersService().signUp(name, password) != null) {
            sendCommand("Successful!");
        } else {
            sendCommand("Signup failed please try again with a new username");
        }
    }

    private User signIn() throws IOException {
        String name = null;
        do {
            sendCommand("Enter username:");
            if (reader.hasNext()) {
                name = reader.nextLine();
            }
        } while (name == null || name.isBlank());
        String password = null;
        do {
            sendCommand("Enter password:");
            if (reader.hasNext()) {
                password = reader.nextLine();
            }
        } while (password == null || password.isBlank());
        User user = server.getUsersService().signIn(name, password);
        return user;
    }

    private void sendCommand(String command) {
        try {
            writer.write(command + "\n");
            writer.flush();
        } catch (IOException ex) {
        }
    }

    protected void sendMessage(String text) {
        try {
            writer.write(text + "\n");
            writer.flush();
        } catch (IOException ex) {
        }
    }

}
