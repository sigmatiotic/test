import java.rmi.*;
import java.rmi.server.*;

public class MyRemoteImpl extends UnicastRemoteObject
        implements MyRemote {

    MyRemoteImpl() throws RemoteException {
        super();
    }

    public String display() {
        return "Hello from Remote System!";
    }
}