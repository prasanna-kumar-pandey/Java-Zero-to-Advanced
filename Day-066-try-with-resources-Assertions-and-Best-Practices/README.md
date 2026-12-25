# Day 066 · try-with-resources, Assertions and Best Practices

_Exception Handling_

## try-with-resources (Java 7)
```java
try (BufferedReader r = Files.newBufferedReader(path);
     BufferedWriter w = Files.newBufferedWriter(out)) {
    ...
}   // r and w are closed automatically, in reverse order, even on exceptions
```
- Works with any `AutoCloseable` (files, sockets, database connections, scanners, your own classes).
- If both the body and `close()` throw, the body's exception is thrown and the close exception is **suppressed** (`getSuppressed()`).
- Java 9: an effectively final variable can be used directly: `try (conn) { ... }`.

## Assertions
`assert condition : "message";` checks internal assumptions during development. **Disabled by default** — enable with `java -ea Main`. Never use them for validating user input.

## Best practices
1. Catch the **most specific** exception; never use empty catch blocks.
2. Don't catch `Exception`/`Throwable` broadly except at the top level (log and exit).
3. Throw early (validate arguments), catch late (where you can really handle it).
4. Don't use exceptions for normal control flow.
5. Include useful context in messages; keep the cause.
6. Clean up with try-with-resources instead of `finally`.
7. Prefer standard exceptions (`IllegalArgumentException`, `IllegalStateException`, `UnsupportedOperationException`).

## Examples

### Example 1: Automatic closing with your own AutoCloseable resource  ([`Example1.java`](Example1.java))

```java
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
```

### Example 2: Suppressed exceptions from close()  ([`Example2.java`](Example2.java))

```java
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
```

### Example 3: Assertions and good vs bad exception handling  ([`Example3.java`](Example3.java))

```java
import java.util.List;

public class Example3 {
    static double powerFactor(double realKw, double apparentKva) {
        if (apparentKva <= 0) throw new IllegalArgumentException("apparent power must be > 0");   // validate input
        double pf = realKw / apparentKva;
        assert pf <= 1.0 : "power factor > 1 means bad measurements: " + pf;                    // internal check
        return pf;
    }

    static int parseOrDefault(String s, int fallback) {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {          // specific, and the fallback is a real decision
            return fallback;
        }
    }

    public static void main(String[] args) {
        boolean enabled = false;
        assert enabled = true;                       // trick: this assignment only happens with -ea
        System.out.println("assertions enabled? " + enabled + " (run with: java -ea ... to enable)");
        System.out.printf("pf = %.3f%n", powerFactor(8.5, 10));
        System.out.printf("pf from bad data = %.3f (no AssertionError because assertions are off)%n", powerFactor(12, 10));

        List<String> raw = List.of("12", "x", "30");
        int sum = 0;
        for (String s : raw) sum += parseOrDefault(s, 0);
        System.out.println("sum with defaults = " + sum);
        // BAD: catch (Exception e) { }   -- swallows every problem silently. Never do this.
    }
}
```

## Practice

1. Write a `Timer` class implementing `AutoCloseable` that prints the elapsed time on close.
2. Copy a text file to another file using try-with-resources with two resources.
3. Add `assert` statements to a sorting method to check the result is sorted, and run with `-ea`.
4. Review an old program of yours and fix any empty catch blocks.

---

[⬅ Day 065](../Day-065-Custom-Exceptions-and-Exception-Chaining/README.md) · [🏠 Home](../README.md) · [Day 067 ➡](../Day-067-Wrapper-Classes-Autoboxing-and-Unboxing/README.md)
