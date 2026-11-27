import java.io.*;
import java.net.*;

public class EchoClient {
    private static final String SERVER_ADDRESS = "localhost";
    private static final int PORT = 1234;
    public static void main(String[] args) {
        try (
            Socket socket = new Socket(SERVER_ADDRESS, PORT);
            BufferedReader userInput = new BufferedReader(
                new InputStreamReader(System.in)
            );
            BufferedReader serverInput = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );
            PrintWriter serverOutput = new PrintWriter(
                socket.getOutputStream(), true
            )
        ) {
            System.out.println("Connected to Echo Server.");
            System.out.println("Type a message (type 'exit' to quit):");
            String message;
            while (true) {
                System.out.print("You: ");
                message = userInput.readLine();
                serverOutput.println(message);
                String response = serverInput.readLine();
                System.out.println("Server: " + response);
                if (message.equalsIgnoreCase("exit")) {
                    break;
                }
            }
        } catch (IOException e) {
            System.out.println(
                "Client error: " + e.getMessage()
            );
        }
    }
}
