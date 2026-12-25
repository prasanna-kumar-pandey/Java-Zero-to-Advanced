# Day 113 · Logging, Debugging and Writing Clean Java

_Advanced Java_

## Logging instead of println
`System.out.println` can't be turned off, filtered or sent to files. A **logger** has **levels** and handlers:
```java
private static final Logger LOG = Logger.getLogger(MyClass.class.getName());   // java.util.logging
LOG.info("started"); LOG.warning("low battery"); LOG.fine("details");           // SEVERE WARNING INFO CONFIG FINE FINER FINEST
```
In industry: **SLF4J + Logback/Log4j2** (`log.info("user {} logged in", id)`). Never log passwords or personal data.

## Debugging
1. Read the **stack trace** from the top ("Caused by" for the root cause).
2. Use the IDE debugger: breakpoints, step over/into, watch variables, conditional breakpoints.
3. Reproduce with the smallest input; add assertions; binary-search the change that broke it (`git bisect`).
4. Tools: `jstack` (thread dumps for deadlocks), `jcmd`, Java Flight Recorder, VisualVM.

## Clean code checklist
- Meaningful names (`calculateMonthlyBill`, not `calc2`); small methods doing one thing.
- No magic numbers → named constants; no duplicated code (DRY).
- Prefer immutability, `final`, early returns, and clear exceptions.
- Follow conventions: one public class per file, standard formatting (IntelliJ: Ctrl+Alt+L).
- Comments explain **why**, not **what**.

## Examples

### Example 1: java.util.logging with levels, a custom format and a log file  ([`Example1.java`](Example1.java))

```java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.logging.FileHandler;
import java.util.logging.Formatter;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
import java.util.logging.StreamHandler;

public class Example1 {
    private static final Logger LOG = Logger.getLogger("microgrid.controller");

    static class OneLine extends Formatter {
        @Override public String format(LogRecord r) { return String.format("%-7s %s%n", r.getLevel(), formatMessage(r)); }
    }

    public static void main(String[] args) throws IOException {
        LOG.setUseParentHandlers(false);                       // don't also print with the default console format
        StreamHandler console = new StreamHandler(System.out, new OneLine());
        console.setLevel(Level.ALL);
        LOG.addHandler(console);
        FileHandler file = new FileHandler("controller.log");   // the same messages also go to a file
        file.setFormatter(new OneLine());
        LOG.addHandler(file);

        LOG.setLevel(Level.INFO);
        LOG.info("controller started");
        LOG.fine("this FINE message is hidden at level INFO");
        LOG.warning("battery at 18%");
        LOG.log(Level.SEVERE, "inverter fault code {0} on unit {1}", new Object[] {"E-42", 3});
        LOG.setLevel(Level.FINE);
        LOG.fine("now FINE messages appear too");
        console.flush();
        file.close();
        System.out.println("log file has " + Files.readAllLines(Path.of("controller.log")).size() + " lines");
        Files.delete(Path.of("controller.log"));
    }
}
```

### Example 2: Reading stack traces and debugging a real bug  ([`Example2.java`](Example2.java))

```java
import java.util.List;

public class Example2 {
    record Reading(String meter, Double kwh) { }

    static double average(List<Reading> readings) {
        double sum = 0;
        for (Reading r : readings) sum += r.kwh();          // BUG: unboxing a null kwh
        return sum / readings.size();
    }

    static double averageFixed(List<Reading> readings) {
        return readings.stream().filter(r -> r.kwh() != null).mapToDouble(Reading::kwh).average().orElse(0);
    }

    public static void main(String[] args) {
        List<Reading> data = List.of(new Reading("EM-1", 12.5), new Reading("EM-2", null), new Reading("EM-3", 9.5));
        try {
            System.out.println(average(data));
        } catch (NullPointerException e) {
            System.out.println("1. exception type   : " + e.getClass().getName());
            System.out.println("2. helpful message  : " + e.getMessage());
            StackTraceElement top = e.getStackTrace()[0];
            System.out.println("3. where it happened: " + top.getMethodName() + "(), line " + top.getLineNumber());
            System.out.println("4. fix: skip or report readings with missing values");
        }
        System.out.println("fixed average = " + averageFixed(data));
    }
}
```

### Example 3: Refactoring messy code into clean code  ([`Example3.java`](Example3.java))

```java
import java.util.List;

public class Example3 {
    // BEFORE: unclear names, magic numbers, one long method
    static double c(double u, int t) {
        double r = 0;
        if (t == 1) { if (u > 100) r = 100 * 3 + (u - 100) * 5.5; else r = u * 3; r = r + 50; }
        else if (t == 2) { r = u * 7.8 + 250; }
        return r * 1.05;
    }

    // AFTER: named constants, an enum, small methods, one responsibility each
    enum ConsumerType {
        DOMESTIC(50) { double energyCharge(double units) { return slab(units, 100, 3.0, 5.5); } },
        COMMERCIAL(250) { double energyCharge(double units) { return units * 7.8; } };

        final double fixedCharge;
        ConsumerType(double fixedCharge) { this.fixedCharge = fixedCharge; }
        abstract double energyCharge(double units);
    }

    static final double ELECTRICITY_DUTY = 0.05;

    static double slab(double units, double slabLimit, double lowRate, double highRate) {
        return Math.min(units, slabLimit) * lowRate + Math.max(0, units - slabLimit) * highRate;
    }

    static double monthlyBill(double units, ConsumerType type) {
        double beforeDuty = type.energyCharge(units) + type.fixedCharge;
        return beforeDuty * (1 + ELECTRICITY_DUTY);
    }

    public static void main(String[] args) {
        for (double units : List.of(80.0, 250.0)) {
            System.out.printf("%.0f units: old domestic %.2f = new %.2f | old commercial %.2f = new %.2f%n",
                units, c(units, 1), monthlyBill(units, ConsumerType.DOMESTIC), c(units, 2), monthlyBill(units, ConsumerType.COMMERCIAL));
        }
        System.out.println("same results, but the new version explains itself");
    }
}
```

## Practice

1. Replace the println calls in one of your programs with a Logger and log levels.
2. Set a conditional breakpoint in IntelliJ that stops only when `i == 500`.
3. Take a thread dump with `jstack` of a deadlocked program and find the cycle.
4. Refactor a 50-line method of yours into small, well-named methods.

---

[⬅ Day 112](../Day-112-Build-Tools-Maven-Gradle-JAR-Files-and-Javadoc/README.md) · [🏠 Home](../README.md) · [Day 114 ➡](../Day-114-Modern-Java-Features-Tour-Java-8-to-21-and-JShell/README.md)
