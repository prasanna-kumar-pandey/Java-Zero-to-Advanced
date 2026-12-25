// Day 064 · Checked vs Unchecked Exceptions, throw and throws
// Multi-catch, rethrow and translating exceptions
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.io.IOException;
import java.io.UncheckedIOException;

public class Example3 {
    static int parsePort(String text) {
        try {
            int port = Integer.parseInt(text.trim());
            if (port < 1 || port > 65_535) throw new IllegalArgumentException("port out of range: " + port);
            return port;
        } catch (NumberFormatException | NullPointerException e) {          // multi-catch
            throw new IllegalArgumentException("invalid port text '" + text + "'", e);   // translate, keep cause
        }
    }

    static String load(String name) {
        try {
            if (name.endsWith(".missing")) throw new IOException("file not found: " + name);
            return "contents of " + name;
        } catch (IOException e) {
            throw new UncheckedIOException(e);                               // checked -> unchecked wrapper
        }
    }

    public static void main(String[] args) {
        for (String s : new String[] {"8080", " 443 ", "70000", "http", null}) {
            try {
                System.out.println("port " + parsePort(s));
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage() + (e.getCause() != null ? "  [cause: " + e.getCause().getClass().getSimpleName() + "]" : ""));
            }
        }
        try { load("settings.missing"); } catch (UncheckedIOException e) { System.out.println("wrapped: " + e.getCause().getMessage()); }
    }
}
