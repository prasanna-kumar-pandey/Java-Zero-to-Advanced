// Day 064 · Checked vs Unchecked Exceptions, throw and throws
// A checked exception must be caught or declared
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.io.IOException;

public class Example1 {
    static String readSensor(int id) throws IOException {          // declares the checked exception
        if (id == 3) throw new IOException("sensor " + id + " not responding");
        return "sensor " + id + ": " + (20 + id * 1.5) + " C";
    }

    static void readAll() throws IOException {                       // passes it on to the caller
        for (int id = 1; id <= 4; id++) System.out.println(readSensor(id));
    }

    public static void main(String[] args) {
        try {
            readAll();
        } catch (IOException e) {                                    // finally handled here
            System.out.println("I/O problem: " + e.getMessage());
        }
        // readSensor(1);   error: unreported exception IOException; must be caught or declared to be thrown
    }
}
