import java.io.*;
import java.net.*;

public class SocketOptionsClient {
    public static void main(String[] args) {
        String serverAddress = "localhost";
        int port = 5001;
        try {
            Socket socket = new Socket(serverAddress, port);
            System.out.println("Connected to server.");
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );
            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true
            );

            out.println("Hello Server!");
            String response = in.readLine();
            System.out.println("Server response: " + response);

            in.close();
            out.close();
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}