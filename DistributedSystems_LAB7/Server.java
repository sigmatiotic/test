import java.rmi.*;
import java.rmi.registry.*;

public class Server {
    public static void main(String[] args) throws Exception {
        LocateRegistry.createRegistry(1099);

        MyRemote obj = new MyRemoteImpl();
        Naming.rebind("rmi://localhost/MyService", obj);

        System.out.println("Server is ready.");
    }
}