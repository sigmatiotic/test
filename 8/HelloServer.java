import HelloApp.*;
import org.omg.CORBA.*;
import org.omg.CosNaming.*;
import org.omg.CosNaming.NamingContextPackage.*;
import org.omg.PortableServer.*;

class HelloImpl extends HelloPOA {
    public String sayHello() {
        return "Hello from CORBA Server!";
    }
}

public class HelloServer {
    public static void main(String[] args) {
        try {
            ORB orb = ORB.init(args, null);

            POA rootPOA = POAHelper.narrow(
                orb.resolve_initial_references("RootPOA"));
            rootPOA.the_POAManager().activate();

            HelloImpl hello = new HelloImpl();
            org.omg.CORBA.Object ref =
                rootPOA.servant_to_reference(hello);

            Hello href = HelloHelper.narrow(ref);

            org.omg.CORBA.Object objRef =
                orb.resolve_initial_references("NameService");
            NamingContextExt ncRef =
                NamingContextExtHelper.narrow(objRef);

            ncRef.rebind(ncRef.to_name("HelloService"), href);

            System.out.println("CORBA Server is ready.");
            orb.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}