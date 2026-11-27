import java.io.*;
import java.net.*;

public class EchoServer {
    private static final int PORT = 1234;
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Echo Server started on port " + PORT);
            System.out.println("Waiting for clients...");
            
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("New client connected: "
                        + clientSocket.getInetAddress());

                ClientHandler clientHandler =
                        new ClientHandler(clientSocket);
                Thread thread = new Thread(clientHandler);
                thread.start();
            }
        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }
}

class ClientHandler implements Runnable {
    private Socket clientSocket;
    public ClientHandler(Socket clientSocket) {
        this.clientSocket = clientSocket;
    }
    @Override
    public void run() {
        try (
            BufferedReader input = new BufferedReader(
                new InputStreamReader(clientSocket.getInputStream())
            );

            PrintWriter output = new PrintWriter(
                clientSocket.getOutputStream(), true
            )
        ) {
            String message;
            while ((message = input.readLine()) != null) {
                System.out.println(
                    "Client " + clientSocket.getInetAddress()
                    + " says: " + message
                );
                output.println("Echo: " + message);
                if (message.equalsIgnoreCase("exit")) {
                    System.out.println(
                        "Client disconnected: "
                        + clientSocket.getInetAddress()
                    );
                    break;
                }
            }
        } catch (IOException e) {
            System.out.println(
                "Client connection error: " + e.getMessage()
            );
        } finally {
            try {
                clientSocket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}