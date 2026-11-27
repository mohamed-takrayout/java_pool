package fr._42.sockets.client;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {

    private final int PORT;

    public Client(int port) {
        this.PORT = port;
    }

    public void start() {
        try (Socket clientSocket = new Socket("127.0.0.1", PORT)) {
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))) {
                try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(clientSocket.getOutputStream()))) {
                    try (Scanner scanner = new Scanner(System.in)) {
                        System.out.println(reader.readLine());
                        String command = scanner.nextLine();
                        writer.write(command + "\n");
                        writer.flush();
                        String name;
                        do {
                            System.out.println(reader.readLine());
                            name = scanner.nextLine();
                            writer.write(name + "\n");
                            writer.flush();
                        } while (name == null || name.isBlank());
                        String password;
                        do {
                            System.out.println(reader.readLine());
                            password = scanner.nextLine();
                            writer.write(password + "\n");
                            writer.flush();
                        } while (password == null || password.isBlank());
                        System.out.println(reader.readLine());
                    }
                }
            }
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }

    }
}
