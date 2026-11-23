package fr._42.sockets.client;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {

    private final int PORT;
    private Scanner reader;
    private BufferedWriter writer;
    private Socket clientSocket;

    public Client(int port) {
        this.PORT = port;
    }

    public void start() {
        try {
            clientSocket = new Socket("127.0.0.1", PORT);
            this.reader = new Scanner(clientSocket.getInputStream());
            this.writer = new BufferedWriter(new OutputStreamWriter(clientSocket.getOutputStream()));
            listen();
            sendMessage();
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }

    public void sendMessage() {
        try (Scanner scanner = new Scanner(System.in)) {
            try {
                while (true) {
                    if (scanner.hasNext()) {
                        String str = scanner.nextLine();
                        if (str.equalsIgnoreCase("Exit")) {
                            System.out.println("You have left the chat.");
                            System.exit(0);
                        }
                        if (str.isBlank()) {
                            continue;
                        }
                        if (clientSocket.isClosed()) {
                            break;
                        }
                        writer.write(str + "\n");
                        writer.flush();
                    }
                }
            } catch (IOException ex) {
                ex.printStackTrace();
                if (clientSocket != null && !clientSocket.isClosed()) {
                    try {
                        clientSocket.close();
                        writer.close();
                        reader.close();
                    } catch (IOException ex1) {
                        ex1.printStackTrace();
                    }
                }
            }
        }
    }

    public void listen() {
        new Thread(() -> {
            try {
                while (true) {
                    if (reader.hasNext()) {
                        String command = reader.nextLine();
                        System.out.println(command);
                    }
                    if (clientSocket.isClosed()) {
                        break;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }
}
