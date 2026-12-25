# Day 087 · Random, UUID, Objects, System and Runtime

_Useful Java APIs_

## Random numbers
| Class | Use |
|-------|-----|
| `java.util.Random` | general purpose; `new Random(seed)` gives a repeatable sequence (tests, simulations) |
| `ThreadLocalRandom.current()` | fast in multithreaded code |
| `java.security.SecureRandom` | passwords, tokens, OTPs (unpredictable) |
| `Math.random()` | quick double in [0, 1) |

Methods: `nextInt(bound)`, `nextInt(lo, hi)` (17), `nextDouble()`, `nextBoolean()`, `nextGaussian()`, `ints(n, lo, hi)`.

## UUID
`UUID.randomUUID()` — a 128-bit unique id ("3f2a…"), good for database keys and file names.

## java.util.Objects
`equals(a, b)` (null-safe), `hash(...)`, `toString(o, default)`, `requireNonNull(o, msg)`, `requireNonNullElse`, `isNull`, `nonNull`, `checkIndex(i, n)`.

## System and Runtime
`System.currentTimeMillis()`, `nanoTime()` (for measuring), `getProperty("java.version")`, `getenv("PATH")`, `lineSeparator()`, `arraycopy`, `exit(code)`; `Runtime.getRuntime().availableProcessors()`, `totalMemory()`, `freeMemory()`, `maxMemory()`.

## Examples

### Example 1: Random, seeds, ThreadLocalRandom and SecureRandom  ([`Example1.java`](Example1.java))

```java
import java.security.SecureRandom;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class Example1 {
    public static void main(String[] args) {
        Random a = new Random(2026), b = new Random(2026);
        System.out.println("same seed, same numbers: " + a.nextInt(100) + "=" + b.nextInt(100) + ", " + a.nextInt(100) + "=" + b.nextInt(100));

        Random r = new Random(7);
        int[] dice = new int[7];
        for (int i = 0; i < 60_000; i++) dice[r.nextInt(6) + 1]++;
        StringBuilder sb = new StringBuilder("dice counts:");
        for (int face = 1; face <= 6; face++) sb.append(' ').append(face).append('=').append(dice[face]);
        System.out.println(sb);

        double sum = 0, sumSq = 0;
        for (int i = 0; i < 100_000; i++) { double g = 230 + 2.5 * r.nextGaussian(); sum += g; sumSq += g * g; }
        double mean = sum / 100_000;
        System.out.printf("gaussian voltage: mean %.2f, sd %.2f%n", mean, Math.sqrt(sumSq / 100_000 - mean * mean));

        int roll = ThreadLocalRandom.current().nextInt(1, 7);
        System.out.println("ThreadLocalRandom roll in 1..6: " + (roll >= 1 && roll <= 6));

        SecureRandom secure = new SecureRandom();
        String otp = String.format("%06d", secure.nextInt(1_000_000));
        System.out.println("6-digit OTP generated, length " + otp.length());
    }
}
```

### Example 2: UUID and the Objects helper class  ([`Example2.java`](Example2.java))

```java
import java.util.Objects;
import java.util.UUID;

public class Example2 {
    record Device(String id, String name) {
        Device {
            Objects.requireNonNull(name, "name must not be null");
            id = Objects.requireNonNullElse(id, UUID.randomUUID().toString());
        }
    }

    public static void main(String[] args) {
        UUID u = UUID.randomUUID();
        System.out.println("UUID length " + u.toString().length() + ", version " + u.version());
        UUID fixed = UUID.nameUUIDFromBytes("meter-EM-7".getBytes());
        System.out.println("name-based UUID is repeatable: " + fixed.equals(UUID.nameUUIDFromBytes("meter-EM-7".getBytes())));

        Device d1 = new Device(null, "Inverter");
        Device d2 = new Device("DEV-42", "Battery");
        System.out.println("auto id length " + d1.id().length() + ", given id " + d2.id());
        try { new Device("x", null); } catch (NullPointerException e) { System.out.println("rejected: " + e.getMessage()); }

        String a = null, b = "x";
        System.out.println("Objects.equals(null, x) " + Objects.equals(a, b) + ", Objects.equals(null, null) " + Objects.equals(null, null));
        System.out.println("Objects.toString(null, \"-\") = " + Objects.toString(a, "-") + ", isNull " + Objects.isNull(a) + ", hash " + (Objects.hash(1, "a") == Objects.hash(1, "a")));
        try { Objects.checkIndex(5, 3); } catch (IndexOutOfBoundsException e) { System.out.println("checkIndex: " + e.getMessage()); }
    }
}
```

### Example 3: System properties, timing and memory with Runtime  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    public static void main(String[] args) {
        System.out.println("Java version  : " + System.getProperty("java.version").split("\\.")[0] + " (feature release)");
        System.out.println("OS            : " + System.getProperty("os.name"));
        System.out.println("line separator: " + (System.lineSeparator().equals("\n") ? "\\n (Unix)" : "\\r\\n (Windows)"));
        System.out.println("PATH defined? : " + (System.getenv("PATH") != null));

        Runtime rt = Runtime.getRuntime();
        System.out.println("processors    : " + (rt.availableProcessors() > 0));
        long before = rt.totalMemory() - rt.freeMemory();
        long[] big = new long[5_000_000];                    // about 40 MB
        big[big.length - 1] = 1;
        long after = rt.totalMemory() - rt.freeMemory();
        System.out.println("used memory grew by roughly 40 MB? " + (after - before > 30_000_000) + ", max heap > 0: " + (rt.maxMemory() > 0));

        long t0 = System.nanoTime();
        double x = 0;
        for (int i = 1; i < 5_000_000; i++) x += Math.sqrt(i);
        long ms = (System.nanoTime() - t0) / 1_000_000;
        System.out.println("5 million square roots took a few ms: " + (ms >= 0) + " (result " + (long) x + ")");
        System.out.println("currentTimeMillis is wall-clock time; nanoTime is for measuring durations");
    }
}
```

## Practice

1. Generate a random strong password of 12 characters with SecureRandom.
2. Simulate tossing a coin 10,000 times with a fixed seed and count heads.
3. Use `Objects.requireNonNull` to validate constructor arguments of a class.
4. Measure how long sorting 1 million random ints takes with `System.nanoTime`.

---

[⬅ Day 086](../Day-086-BigDecimal-and-BigInteger/README.md) · [🏠 Home](../README.md) · [Day 088 ➡](../Day-088-Locale-NumberFormat-and-Properties-Files/README.md)
