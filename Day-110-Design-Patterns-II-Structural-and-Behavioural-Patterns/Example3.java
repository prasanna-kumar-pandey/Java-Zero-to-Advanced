// Day 110 · Design Patterns II: Structural and Behavioural Patterns
// Command with undo, and a State machine
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.ArrayDeque;
import java.util.Deque;

interface Command { void execute(); void undo(); String name(); }

class Breaker {
    boolean closed = false;
    int operations = 0;
}

class CloseCommand implements Command {
    private final Breaker b;
    CloseCommand(Breaker b) { this.b = b; }
    public void execute() { b.closed = true; b.operations++; }
    public void undo() { b.closed = false; }
    public String name() { return "CLOSE"; }
}

class OpenCommand implements Command {
    private final Breaker b;
    OpenCommand(Breaker b) { this.b = b; }
    public void execute() { b.closed = false; b.operations++; }
    public void undo() { b.closed = true; }
    public String name() { return "OPEN"; }
}

enum Light {                                                    // STATE: each state knows the next one
    RED { Light next() { return GREEN; } int seconds() { return 40; } },
    GREEN { Light next() { return YELLOW; } int seconds() { return 35; } },
    YELLOW { Light next() { return RED; } int seconds() { return 5; } };
    abstract Light next();
    abstract int seconds();
}

public class Example3 {
    public static void main(String[] args) {
        Breaker cb = new Breaker();
        Deque<Command> history = new ArrayDeque<>();
        for (Command c : new Command[] {new CloseCommand(cb), new OpenCommand(cb), new CloseCommand(cb)}) {
            c.execute();
            history.push(c);
            System.out.println("executed " + c.name() + " -> breaker " + (cb.closed ? "closed" : "open"));
        }
        while (!history.isEmpty()) {
            Command c = history.pop();
            c.undo();
            System.out.println("undo " + c.name() + " -> breaker " + (cb.closed ? "closed" : "open"));
        }

        Light l = Light.RED;
        int t = 0;
        StringBuilder cycle = new StringBuilder();
        for (int i = 0; i < 4; i++) { cycle.append(String.format("t=%3ds %s, ", t, l)); t += l.seconds(); l = l.next(); }
        System.out.println(cycle + "...");
    }
}
