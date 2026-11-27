import java.rmi.*;

public interface MyRemote extends Remote {
    String display() throws RemoteException;
}