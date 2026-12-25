// Day 052 · Interfaces: Contracts, default, static and private Methods
// default, static and private interface methods and the diamond problem
// Run: java Example2.java        (or: javac Example2.java && java Example2)
interface Logger {
    default void log(String msg) { System.out.println(prefix() + msg); }
    private String prefix() { return "[LOG] "; }                 // private helper (Java 9)
    static Logger console() { return new Logger() { }; }        // static factory
}

interface Auditor {
    default void log(String msg) { System.out.println("[AUDIT] " + msg); }
}

class PaymentService implements Logger, Auditor {
    @Override
    public void log(String msg) {               // two defaults clash: we must override
        Logger.super.log(msg);                  // and may call either one
        Auditor.super.log(msg);
    }

    void pay(String who, double amount) { log("paid Rs " + amount + " to " + who); }
}

public class Example2 {
    public static void main(String[] args) {
        Logger.console().log("system started");
        new PaymentService().pay("Electricity Board", 2_430.0);
    }
}
