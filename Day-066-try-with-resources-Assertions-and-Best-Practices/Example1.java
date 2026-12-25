// Day 066 · try-with-resources, Assertions and Best Practices
// Automatic closing with your own AutoCloseable resource
// Run: java Example1.java        (or: javac Example1.java && java Example1)
class Connection implements AutoCloseable {
    private final String name;
    Connection(String name) { this.name = name; System.out.println("open  " + name); }
    void send(String msg) {
        if (msg.contains("ERROR")) throw new IllegalStateException("device rejected: " + msg);
        System.out.println("send  " + name + " <- " + msg);
    }
    @Override public void close() { System.out.println("close " + name); }
}

public class Example1 {
    public static void main(String[] args) {
        try (Connection modbus = new Connection("modbus://plc-1");
             Connection mqtt = new Connection("mqtt://broker")) {
            modbus.send("READ 40001");
            mqtt.send("publish voltage=231");
            mqtt.send("ERROR frame");
            System.out.println("not reached");
        } catch (IllegalStateException e) {
            System.out.println("caught after both closed (reverse order): " + e.getMessage());
        }
    }
}
