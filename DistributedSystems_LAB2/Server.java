import java.io.*;
import java.net.*;
import java.util.*;

public class Server {
    private static final int PORT = 5001;
    private static final ArrayList<ClientHandler> clients =
            new ArrayList<>();
    public static void main(String[] args) {
        System.out.println("Starting Chat Server...");
        try (ServerSocket serverSocket =
                     new ServerSocket(PORT)) {
            System.out.println(
                    "Server started on port " + PORT
            );
            System.out.println(
                    "Waiting for clients..."
            );
            while (true) {
                Socket socket =
                        serverSocket.accept();
                System.out.println(
                        "Client connected: "
                                + socket.getInetAddress()
                );
                ClientHandler client =
                        new ClientHandler(socket);
                synchronized (clients) {
                    clients.add(client);
                }
                client.start();
            }
        } catch (IOException e) {
            System.out.println(
                    "Server Error: " + e.getMessage()
            );
        }
    }

    public static void broadcast(
            String message,
            ClientHandler sender) {
        synchronized (clients) {
            for (ClientHandler client : clients) {
                if (client != sender) {
                    client.sendMessage(message);
                }
            }
        }
    }

    public static void removeClient(
            ClientHandler client) {
        synchronized (clients) {
            clients.remove(client);
        }
        System.out.println(
                "Client disconnected."
        );
    }

    static class ClientHandler extends Thread {
        private final Socket socket;
        private BufferedReader reader;
        private PrintWriter writer;
        public ClientHandler(Socket socket) {
            this.socket = socket;
            try {
                reader = new BufferedReader(
                        new InputStreamReader(
                                socket.getInputStream()
                        )
                );
                writer = new PrintWriter(
                        socket.getOutputStream(),
                        true
                );
            } catch (IOException e) {
                System.out.println(
                        "Could not create client handler."
                );
            }
        }

        @Override
        public void run() {
            try {
                String message;
                while (
                        (message = reader.readLine())
                                != null
                ) {
                    if (!message.trim().isEmpty()) {
                        System.out.println(
                                "Message: " + message
                        );
                        Server.broadcast(
                                message,
                                this
                        );
                    }
                }
            } catch (IOException e) {
                System.out.println(
                        "Connection lost."
                );
            } finally {
                Server.removeClient(this);
                try {
                    socket.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        public void sendMessage(
                String message) {

            writer.println(message);
        }
    }
}
