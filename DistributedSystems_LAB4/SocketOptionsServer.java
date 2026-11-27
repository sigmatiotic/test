import java.io.*;
import java.net.*;

public class SocketOptionsServer {
    public static void main(String[] args) {
        int port = 5001;
        try {
            ServerSocket serverSocket = new ServerSocket(port);
            System.out.println("Server started...");
            System.out.println("Waiting for client...");
            Socket socket = serverSocket.accept();
            System.out.println("Client connected: "
                    + socket.getInetAddress());
            socket.setKeepAlive(true);
            socket.setSoLinger(true, 5);
            socket.setSendBufferSize(8192);
            socket.setReceiveBufferSize(8192);
            socket.setTcpNoDelay(true);

            System.out.println("\n--- Socket Options ---");
            System.out.println("SO_KEEPALIVE: "
                    + socket.getKeepAlive());
            System.out.println("SO_LINGER: "
                    + socket.getSoLinger());
            System.out.println("SO_SNDBUF: "
                    + socket.getSendBufferSize());
            System.out.println("SO_RCVBUF: "
                    + socket.getReceiveBufferSize());
            System.out.println("TCP_NODELAY: "
                    + socket.getTcpNoDelay());
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );
            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true
            );

            String message = in.readLine();
            System.out.println("\nMessage from client: " + message);
            out.println("Message received by server");

            in.close();
            out.close();
            socket.close();
            serverSocket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
