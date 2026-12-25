// Day 092 · Serialization: Saving Objects
// What gets saved: a non-serializable field fails, transient fixes it
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Connection { }                                  // NOT Serializable

class BadSession implements Serializable {
    private static final long serialVersionUID = 1L;
    @SuppressWarnings("serial")                       // javac warns: non-serializable field in a serializable class
    Connection conn = new Connection();
}

class GoodSession implements Serializable {
    private static final long serialVersionUID = 1L;
    String user = "prasanna";
    transient Connection conn = new Connection();     // re-create after loading
    int loginCount = 3;
}

public class Example3 {
    static byte[] toBytes(Object o) throws IOException {
        ByteArrayOutputStream b = new ByteArrayOutputStream();
        try (ObjectOutputStream out = new ObjectOutputStream(b)) { out.writeObject(o); }
        return b.toByteArray();
    }

    public static void main(String[] args) throws Exception {
        try {
            toBytes(new BadSession());
        } catch (NotSerializableException e) {
            System.out.println("NotSerializableException: " + e.getMessage());
        }
        byte[] bytes = toBytes(new GoodSession());
        try (ObjectInputStream in = new ObjectInputStream(new ByteArrayInputStream(bytes))) {
            GoodSession g = (GoodSession) in.readObject();
            System.out.println("restored user " + g.user + ", logins " + g.loginCount + ", conn " + g.conn + " (transient -> null)");
        }
    }
}
