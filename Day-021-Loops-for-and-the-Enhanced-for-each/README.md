# Day 021 · Loops: for and the Enhanced for-each

_Control Flow_

## for
```java
for (int i = 0; i < n; i++) { ... }
for (int i = 10; i >= 1; i--) { ... }
for (int i = 0, j = n - 1; i < j; i++, j--) { ... }
for (;;) { ... }                              // infinite
```
Order: init → condition → body → update → condition → …

## Enhanced for (for-each), Java 5
```java
for (int mark : marks) { ... }                // arrays
for (String name : names) { ... }             // any Iterable (List, Set, ...)
```
- Simpler and safer (no index mistakes).
- **Limitations**: no index, can't go backwards, assigning to the loop variable does not change the array, can't remove from a list while iterating (use an `Iterator`).

## Which loop?
| Situation | Loop |
|-----------|------|
| fixed count / need the index | `for` |
| visit every element | for-each |
| unknown count, maybe zero | `while` |
| at least once | `do-while` |

## Examples

### Example 1: Counting loops and a series  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) System.out.print(i + " ");
        System.out.println();
        for (int i = 50; i >= 0; i -= 10) System.out.print(i + " ");
        System.out.println();
        for (int i = 1; i <= 1024; i *= 2) System.out.print(i + " ");
        System.out.println();

        double pi = 0;
        for (int k = 0; k < 1_000_000; k++)
            pi += (k % 2 == 0 ? 4.0 : -4.0) / (2 * k + 1);      // Leibniz series
        System.out.printf("pi from 1 million terms = %.6f%n", pi);

        long fact = 1;
        for (int i = 2; i <= 15; i++) fact *= i;
        System.out.println("15! = " + fact);
    }
}
```

### Example 2: for-each over arrays and lists, and its limitations  ([`Example2.java`](Example2.java))

```java
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Example2 {
    public static void main(String[] args) {
        int[] marks = {72, 88, 95, 61, 79};
        int total = 0;
        for (int m : marks) total += m;
        System.out.println("total = " + total + ", average = " + total / (double) marks.length);

        for (int m : marks) m = 100;                     // changes only the copy in m
        System.out.println("after the 'for-each assignment' marks[0] is still " + marks[0]);

        List<String> cities = new ArrayList<>(List.of("Delhi", "Ambala", "Kurukshetra", "Agra"));
        for (String c : cities) System.out.print(c + " ");
        System.out.println();

        Iterator<String> it = cities.iterator();          // removing while iterating needs an Iterator
        while (it.hasNext())
            if (it.next().startsWith("A")) it.remove();
        System.out.println("without A-cities: " + cities);
    }
}
```

### Example 3: A table of values: three-phase power for different loads  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    public static void main(String[] args) {
        double vLine = 415;
        System.out.printf("%6s %8s %10s %10s %10s%n", "I (A)", "pf", "P (kW)", "Q (kVAR)", "S (kVA)");
        for (int current = 10; current <= 50; current += 10) {
            for (double pf = 0.8; pf <= 1.0001; pf += 0.1) {
                double s = Math.sqrt(3) * vLine * current / 1000;
                System.out.printf("%6d %8.1f %10.2f %10.2f %10.2f%n", current, pf, s * pf, s * Math.sin(Math.acos(Math.min(pf, 1))), s);
            }
        }
    }
}
```

## Practice

1. Print the first 20 Fibonacci numbers with a for loop.
2. Print every second element of an array with a for loop, then all elements with for-each.
3. Compute e using 1 + 1/1! + 1/2! + … with 15 terms.
4. Why does `for (double x = 0; x != 1.0; x += 0.1)` never stop?

---

[⬅ Day 020](../Day-020-Loops-while-and-do-while/README.md) · [🏠 Home](../README.md) · [Day 022 ➡](../Day-022-Nested-Loops-Labelled-break-and-continue/README.md)
