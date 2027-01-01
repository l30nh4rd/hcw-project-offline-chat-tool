package at.ac.hcw.service;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server implements Runnable {
    private final int port;
    private ServerSocket serverSocket;

    public Server(int port) {
        this.port = port;
    }

    public void start() throws IOException{
        serverSocket = new ServerSocket(port);
        Thread serverThread = new Thread(this);
        serverThread.setDaemon(true);
        serverThread.start();
    }

    @Override
    public void run() {
        try (ServerSocket socket = serverSocket) {
            System.out.println("Server started on port: " + port);
            while (true) {
                ClientHandler client = new ClientHandler(socket.accept()); // accept incoming client connection
                Thread clientThread = new Thread(client);
                clientThread.setDaemon(true);
                clientThread.start();
            }
        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }

        public void stop() {
        try {
            if (serverSocket != null) {
                serverSocket.close();
            }
        } catch (IOException e) {
            System.out.println("Error stopping server: " + e.getMessage());
        }
    }
    
    public boolean isRunning() {
        return serverSocket != null && !serverSocket.isClosed();
    }

    private class ClientHandler implements Runnable { // handle client connection in aseparate thread
        private final Socket socket;
        private DataInputStream dataInputStream;
        private DataOutputStream dataOutputStream;

        ClientHandler(Socket socket) throws IOException {
            this.socket = socket;
            this.dataInputStream = new DataInputStream(socket.getInputStream());
            this.dataOutputStream = new DataOutputStream(socket.getOutputStream()); // input and output streams for the
                                                                                    // client socket
        }

        @Override
        public void run() {
            try (socket) {
                while (true) {
                    String input = dataInputStream.readUTF();
                    System.out.println("Server received: " + input);
                    dataOutputStream.writeUTF("OK");
                }
            } catch (IOException e) {
                System.out.println("Client disconnected ");
            }
        }
    }
}