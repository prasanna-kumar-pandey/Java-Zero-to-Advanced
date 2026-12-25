# Day 039 · StringBuilder and StringBuffer

_Strings_

## Mutable strings
| | String | StringBuilder | StringBuffer |
|--|--------|---------------|--------------|
| mutable | no | yes | yes |
| thread-safe | yes (immutable) | **no** | yes (synchronized methods) |
| speed | slow for repeated changes | fastest | slower than Builder |
| use | fixed text | building text in one thread | legacy / shared between threads |

## Main methods
`append(x)`, `insert(i, x)`, `delete(start, end)`, `deleteCharAt(i)`, `replace(start, end, s)`, `reverse()`, `setCharAt(i, c)`, `setLength(n)`, `charAt`, `indexOf`, `length()`, `capacity()`, `toString()`.

Methods return the builder itself → **chaining**: `sb.append("a").append(1).reverse()`.

## Capacity
Starts at 16 characters (or `new StringBuilder(1000)`), grows automatically (about ×2) when full.

## equals
`StringBuilder` does **not** override `equals`: compare `sb1.toString().equals(sb2.toString())` or `sb1.compareTo(sb2) == 0` (Java 11).

## Examples

### Example 1: StringBuilder methods and chaining  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Java");
        sb.append(" is").append(' ').append("fun").append('!').append(2026);
        System.out.println("append  : " + sb);
        sb.insert(0, ">> ");
        System.out.println("insert  : " + sb);
        sb.delete(sb.length() - 4, sb.length());
        System.out.println("delete  : " + sb);
        sb.replace(3, 7, "JAVA");
        System.out.println("replace : " + sb);
        sb.setCharAt(sb.length() - 1, '?');
        System.out.println("setChar : " + sb);
        sb.deleteCharAt(0).deleteCharAt(0);
        System.out.println("delChar : [" + sb + "]");
        System.out.println("reverse : " + new StringBuilder("level up").reverse());
        System.out.println("indexOf fun: " + sb.indexOf("fun") + ", length " + sb.length() + ", capacity " + sb.capacity());
        sb.setLength(5);
        System.out.println("setLength(5): [" + sb + "]");
    }
}
```

### Example 2: Building a formatted table with StringBuilder  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    public static void main(String[] args) {
        String[] items = {"LED bulb 9W", "Ceiling fan", "Refrigerator", "Air conditioner"};
        double[] watts = {9, 75, 150, 1500};
        double[] hoursPerDay = {6, 10, 24, 5};

        StringBuilder table = new StringBuilder(512);
        String line = "+" + "-".repeat(18) + "+" + "-".repeat(9) + "+" + "-".repeat(13) + "+\n";
        table.append(line).append(String.format("|%-18s|%9s|%13s|%n", "Appliance", "Watts", "kWh / month")).append(line);
        double total = 0;
        for (int i = 0; i < items.length; i++) {
            double kwh = watts[i] * hoursPerDay[i] * 30 / 1000;
            total += kwh;
            table.append(String.format("|%-18s|%9.0f|%13.1f|%n", items[i], watts[i], kwh));
        }
        table.append(line).append(String.format("|%-18s|%9s|%13.1f|%n", "TOTAL", "", total)).append(line);
        System.out.print(table);
    }
}
```

### Example 3: StringBuffer is thread-safe, StringBuilder is not  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    public static void main(String[] args) throws InterruptedException {
        StringBuffer safe = new StringBuffer();
        StringBuilder unsafe = new StringBuilder();
        Runnable task = () -> {
            for (int i = 0; i < 20_000; i++) {
                safe.append('x');
                synchronized (unsafe) { unsafe.append('x'); }   // without this lock characters can get lost
            }
        };
        Thread t1 = new Thread(task), t2 = new Thread(task);
        t1.start(); t2.start();
        t1.join(); t2.join();
        System.out.println("StringBuffer length : " + safe.length() + " (expected 40000)");
        System.out.println("StringBuilder length: " + unsafe.length() + " (correct only because we locked it)");
        System.out.println("equals trap: " + new StringBuilder("a").equals(new StringBuilder("a"))
                + ", compareTo: " + new StringBuilder("a").compareTo(new StringBuilder("a")));
    }
}
```

## Practice

1. Reverse each word of a sentence in place using StringBuilder.
2. Insert commas into a long number in Indian style (12,34,567).
3. Remove all vowels from a string with StringBuilder.
4. Measure the difference between StringBuilder and StringBuffer for 10 million appends.

---

[⬅ Day 038](../Day-038-Important-String-Methods/README.md) · [🏠 Home](../README.md) · [Day 040 ➡](../Day-040-The-Character-Class-and-Unicode/README.md)
