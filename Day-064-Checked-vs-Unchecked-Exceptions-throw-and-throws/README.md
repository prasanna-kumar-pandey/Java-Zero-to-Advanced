# Day 064 · Checked vs Unchecked Exceptions, throw and throws

_Exception Handling_

## Checked exceptions
Subclasses of `Exception` but not `RuntimeException` (`IOException`, `FileNotFoundException`, `SQLException`, `InterruptedException`, `ClassNotFoundException`). The compiler forces you to:
- **catch** them, or
- **declare** them with `throws` in the method signature.

They represent **recoverable** conditions outside the program's control.

## Unchecked exceptions
`RuntimeException` and its subclasses, and `Error`. Usually **bugs** (null, bad index, bad argument). No need to declare them.

## throw vs throws
```java
void setAge(int age) {
    if (age < 0) throw new IllegalArgumentException("age < 0");   // throw: raise one now
}
String read(Path p) throws IOException { ... }                      // throws: may propagate
```

## Rethrowing and translating
Catch a low-level exception and throw a meaningful one (keep the **cause**): `throw new ConfigException("bad config", e);`

## Examples

### Example 1: A checked exception must be caught or declared  ([`Example1.java`](Example1.java))

```java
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
```

### Example 2: Validating arguments with throw  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    static double emi(double principal, double annualRatePercent, int months) {
        if (principal <= 0) throw new IllegalArgumentException("principal must be positive: " + principal);
        if (annualRatePercent < 0 || annualRatePercent > 50) throw new IllegalArgumentException("unrealistic rate: " + annualRatePercent);
        if (months <= 0) throw new IllegalArgumentException("months must be positive");
        double r = annualRatePercent / 12 / 100;
        if (r == 0) return principal / months;
        double f = Math.pow(1 + r, months);
        return principal * r * f / (f - 1);
    }

    public static void main(String[] args) {
        double[][] cases = {{500_000, 8.5, 60}, {500_000, 0, 50}, {-1, 8, 12}, {200_000, 75, 24}};
        for (double[] c : cases) {
            try {
                System.out.printf("EMI(%.0f, %.1f%%, %d) = %.2f%n", c[0], c[1], (int) c[2], emi(c[0], c[1], (int) c[2]));
            } catch (IllegalArgumentException e) {
                System.out.println("rejected: " + e.getMessage());
            }
        }
    }
}
```

### Example 3: Multi-catch, rethrow and translating exceptions  ([`Example3.java`](Example3.java))

```java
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
```

## Practice

1. Write a method that declares `throws InterruptedException` and calls `Thread.sleep`.
2. Throw `IllegalStateException` when `withdraw` is called on a closed account.
3. Catch a `NumberFormatException` and rethrow it as an `IllegalArgumentException` with a cause.
4. Can an overriding method declare a broader checked exception than the parent? Try it.

---

[⬅ Day 063](../Day-063-Exceptions-try-catch-finally-and-the-Hierarchy/README.md) · [🏠 Home](../README.md) · [Day 065 ➡](../Day-065-Custom-Exceptions-and-Exception-Chaining/README.md)
