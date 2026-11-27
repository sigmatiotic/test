import java.io.*;
import java.net.*;
import java.util.Date;
public class DayTimeServer {
    public static void main(String[] args) {
        int port = 5001;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("DayTime Server started...");
            System.out.println("Listening on port: " + port);
            while (true) {
                Socket clientSocket = serverSocket.accept();

                ClientHandler clientHandler = new ClientHandler(clientSocket);
                Thread thread = new Thread(clientHandler);
                thread.start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

class ClientHandler implements Runnable {
    private Socket clientSocket;
    public ClientHandler(Socket socket) {
        this.clientSocket = socket;
    }
    @Override
    public void run() {
        try {
            String clientIP =
                    clientSocket.getInetAddress().getHostAddress();
                    
            System.out.println("Client connected: " + clientIP);

            PrintWriter out = new PrintWriter(
                    clientSocket.getOutputStream(), true
            );

            Date currentDate = new Date();
            out.println("Current Date and Time: " + currentDate);
            System.out.println(
                    "Date and time sent to client: " + clientIP
            );

            out.close();
            clientSocket.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}