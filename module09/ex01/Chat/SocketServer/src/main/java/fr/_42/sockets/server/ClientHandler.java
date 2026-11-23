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
                writer.write("Error : Authentication failed, if you don't have accout please singUp first\n");
                writer.flush();
            }
        }
    }

    @Override
    public void run() {
        try {
            writer.write("Hello from Server!\n");
            writer.flush();
            while (!isAuthenticated()) {
                if (reader.hasNext()) {
                    String command = reader.nextLine();
                    authenticate(command);
                }
            }
            writer.write("Start messaging\n");
            writer.flush();
            server.getClients().put(this, clientUser);
            while (true) {
                try {
                    String text = reader.nextLine();
                    Message message = new Message(clientUser.getId(), text);
                    server.getMessagesRepositoryImpl().save(message);
                    // System.out.println(text);
                    server.sendMessageToAllClients(clientUser.getUsername() + ": " + text);
                } catch (Exception e) {
                    break;
                }
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        } finally {
            server.getClients().remove(this);
        }
    }

    public void close() {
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
            writer.write("Enter username:\n");
            writer.flush();
            name = reader.nextLine();
        } while (name == null || name.isBlank());
        String password;
        do {
            writer.write("Enter password:\n");
            writer.flush();
            password = reader.nextLine();
        } while (password == null || password.isBlank());
        if (server.getUsersService().signUp(name, password) != null) {
            writer.write("Successful!\n");
            writer.flush();
        } else {
            writer.write("Signup failed please try again with a new username \n");
            writer.flush();
        }
    }

    private User signIn() throws IOException {
        String name;
        do {
            writer.write("Enter username:\n");
            writer.flush();
            name = reader.nextLine();
        } while (name == null || name.isBlank());
        String password;
        do {
            writer.write("Enter password:\n");
            writer.flush();
            password = reader.nextLine();
        } while (password == null || password.isBlank());
        User user = server.getUsersService().signIn(name, password);
        if (user != null) {
            return user;
        }
        return null;
    }

    protected void sendMessage(String text) {
        try {
            writer.write(text + "\n");
            writer.flush();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

}
