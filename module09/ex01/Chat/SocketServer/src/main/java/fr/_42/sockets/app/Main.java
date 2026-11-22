package fr._42.sockets.app;

import fr._42.sockets.server.Server;

public class Main {

    public static void main(String[] args) {
        int port;
        try {
            if (args.length != 1) {
                System.err.println("Usage : java -jar target/server.jar --port=8081");
                return;
            }
            String[] arg = args[0].split("=");
            if (arg.length != 2 || !arg[0].equals("--port")) {
                System.err.println("Usage : java -jar target/server.jar --port=8081");
                return;
            }
            port = Integer.parseInt(arg[1]);
            Server server = new Server(port);
            server.start();
        } catch (NumberFormatException e) {
            System.err.println("Usage : java -jar target/server.jar --port=8081");
        }
    }
}
