// Day 066 · try-with-resources, Assertions and Best Practices
// Suppressed exceptions from close()
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.io.IOException;

class FlakyResource implements AutoCloseable {
    void use() { System.out.println("using the resource"); }

    @Override
    public void close() throws IOException { throw new IOException("close failed"); }
}

public class Example2 {
    public static void main(String[] args) {
        try (FlakyResource r = new FlakyResource()) {
            r.use();
            throw new IllegalStateException("main work failed");
        } catch (Exception e) {
            System.out.println("primary   : " + e.getMessage());
            for (Throwable s : e.getSuppressed()) System.out.println("suppressed: " + s.getMessage());
        }

        FlakyResource reused = new FlakyResource();
        try (reused) {                                        // Java 9: effectively final variable
            reused.use();
        } catch (IOException e) {
            System.out.println("only the close failed: " + e.getMessage());
        }
    }
}
