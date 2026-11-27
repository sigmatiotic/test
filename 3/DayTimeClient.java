import java.io.*;
import java.net.*;
public class DayTimeClient {
    public static void main(String[] args) {
        String serverAddress = "localhost";
        int port = 5001;
        try {
            Socket socket = new Socket(serverAddress, port);
            System.out.println("Connected to server!");
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );
            String response = in.readLine();
            System.out.println(response);
            in.close();
            socket.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}