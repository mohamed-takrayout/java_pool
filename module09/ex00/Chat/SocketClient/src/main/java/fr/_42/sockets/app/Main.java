package fr._42.sockets.app;

import fr._42.sockets.client.Client;

public class Main {

    public static void main(String[] args) {
        int port;
        try {
            if (args.length != 1) {
                System.err.println("Usage : java -jar target/client.jar --server-port=SERVER_PORT");
                return;
            }
            String[] arg = args[0].split("=");
            if (arg.length != 2 || !arg[0].equals("--server-port")) {
                System.err.println("Usage : java -jar target/client.jar --server-port=SERVER_PORT");
                return;
            }
            port = Integer.parseInt(arg[1]);
            Client client = new Client(port);
            client.start();
        } catch (NumberFormatException e) {
            System.err.println("Usage : java -jar target/client.jar --server-port=SERVER_PORT");
        }
    }
}
