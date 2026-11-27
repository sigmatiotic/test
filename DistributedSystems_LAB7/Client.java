import java.rmi.*;

public class Client {
    public static void main(String[] args) throws Exception {
        MyRemote obj = (MyRemote)
            Naming.lookup("rmi://localhost/MyService");

        System.out.println(obj.display());
    }
}