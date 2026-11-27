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
    private boolean isBothReaderWriterOpen = true;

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
                while (isBothReaderWriterOpen) {
                    String str = scanner.nextLine();
                    if (clientSocket.isClosed() || clientSocket.isOutputShutdown()) {
                        break;
                    }
                    if (str.isBlank()) {
                        continue;
                    }
                    sendMessage(str);
                }
            } catch (IOException ex) {
                System.err.println("Connection lost: " + ex.getMessage());
                close();
            }
            isBothReaderWriterOpen = false;
            System.exit(0);
        }
    }

    public void listen() {
        new Thread(() -> {
            try {
                while (isBothReaderWriterOpen && reader.hasNext()) {
                    String command = reader.nextLine();
                    if (command.equalsIgnoreCase("Exit")) {
                        close();
                        break;
                    }
                    System.out.println(command);
                }
            } catch (Exception e) {
                if (!clientSocket.isClosed()) {
                    System.err.println("Connection lost: " + e.getMessage());
                }
            }
            isBothReaderWriterOpen = false;
            System.exit(0);
        }).start();
    }

    private void sendMessage(String str) throws IOException {
        writer.write(str + "\n");
        writer.flush();
    }

    private void close() {
        try {
            if (clientSocket != null && !clientSocket.isClosed()) {
                clientSocket.close();
            }
        } catch (IOException ignored) {
        }
    }
}
