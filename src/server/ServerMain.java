package server;

import java.net.ServerSocket;
import java.net.Socket;

public class ServerMain {

    public static void main(String[] args) {
        try {
            // Create server socket on port 6000
            ServerSocket serverSocket = new ServerSocket(6000);
            System.out.println("Server started... Waiting for clients");

            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Client connected");

                ServerThread serverThread = new ServerThread(socket);
                serverThread.start();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
