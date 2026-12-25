# Day 015 · Formatted Output: printf, String.format and Formatting Numbers

_Basics_

## printf / String.format / formatted
```java
System.out.printf("%-10s %5d %8.2f%n", name, qty, price);
String s = String.format("%05d", 42);       // "00042"
String t = "%s = %.3f".formatted("pi", Math.PI);   // Java 15+
```
| Specifier | For | Example output |
|-----------|-----|----------------|
| `%d` | integers (int, long, byte, short, BigInteger) | `42` |
| `%f`, `%.2f` | decimals | `3.14` |
| `%e` | scientific | `3.141593e+00` |
| `%s` | anything (calls `toString()`) | `hello` |
| `%c` | char | `A` |
| `%b` | boolean | `true` |
| `%x`, `%X`, `%o` | hex, HEX, octal | `ff` |
| `%n` | platform newline (prefer it to `\n`) | |
| `%%` | a percent sign | `%` |

Flags: `-` left align, `0` zero pad, `+` show sign, `,` thousands separator, `(` negatives in parentheses; width and precision: `%10.3f`.

## Locale
Number formats depend on the locale: `String.format(Locale.GERMANY, "%,.2f", 1234.5)` → `1.234,50`. Java's `DecimalFormat` only supports groups of equal size, so the Indian style (1,23,45,678) needs a small helper method (see example 3) or the ICU4J library.

## Other tools
`String.join`, `StringBuilder`, `DecimalFormat("#,##0.00")`, `NumberFormat.getCurrencyInstance`.

## Examples

### Example 1: printf specifiers, flags, width and precision  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    public static void main(String[] args) {
        int n = 255;
        double x = 31415.926535;
        System.out.printf("[%d] [%8d] [%-8d] [%08d] [%+d]%n", n, n, n, n, n);
        System.out.printf("[%x] [%X] [%o] [%#x]%n", n, n, n, n);
        System.out.printf("[%f] [%.2f] [%12.3f] [%,.2f] [%e]%n", x, x, x, x, x);
        System.out.printf("[%s] [%10s] [%-10s] [%.3s]%n", "Java", "Java", "Java", "Java");
        System.out.printf("[%c] [%b] [%(.1f] [%%]%n", 'J', true, -12.5);
        String s = String.format("%s scored %d/%d", "Meera", 88, 100);
        System.out.println(s + " | " + "%.4f".formatted(Math.E));
    }
}
```

### Example 2: A neatly formatted marks table  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    public static void main(String[] args) {
        String[] names = {"Aditya", "Bhumi", "Chetan", "Deepa"};
        int[][] marks = {{78, 85, 92}, {91, 88, 95}, {55, 62, 48}, {82, 79, 88}};
        System.out.printf("%-8s %6s %8s %9s %8s%n", "Name", "Maths", "Physics", "Circuits", "Percent");
        System.out.println("-".repeat(43));
        for (int i = 0; i < names.length; i++) {
            int total = marks[i][0] + marks[i][1] + marks[i][2];
            System.out.printf("%-8s %6d %8d %9d %7.2f%%%n", names[i], marks[i][0], marks[i][1], marks[i][2], total / 3.0);
        }
    }
}
```

### Example 3: Locales, Indian number grouping and currency  ([`Example3.java`](Example3.java))

```java
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;

public class Example3 {
    /** Indian digit grouping: last 3 digits, then groups of 2 (1,23,45,678.90). */
    static String indian(double value) {
        String s = String.format(Locale.US, "%.2f", Math.abs(value));
        String whole = s.substring(0, s.indexOf('.')), frac = s.substring(s.indexOf('.'));
        StringBuilder out = new StringBuilder();
        int len = whole.length();
        for (int i = 0; i < len; i++) {
            out.append(whole.charAt(i));
            int left = len - 1 - i;                       /* digits still to come */
            if (left > 0 && (left == 3 || (left > 3 && (left - 3) % 2 == 0))) out.append(',');
        }
        return (value < 0 ? "-" : "") + out + frac;
    }

    public static void main(String[] args) {
        double amount = 12345678.9;
        System.out.println("US      : " + String.format(Locale.US, "%,.2f", amount));
        System.out.println("Germany : " + String.format(Locale.GERMANY, "%,.2f", amount));
        System.out.println("India   : " + indian(amount) + "  (helper method)");
        System.out.println("Currency: " + "\u20B9" + indian(amount));
        System.out.println("Percent : " + NumberFormat.getPercentInstance(Locale.US).format(0.875));
        System.out.println("Pattern : " + new DecimalFormat("#,##0.000").format(3.14159));
        System.out.println("Joined  : " + String.join(" | ", "R", "Y", "B"));
    }
}
```

## Practice

1. Print a multiplication table of 1–10 with each column 4 characters wide.
2. Print a salary slip with right-aligned amounts using `%,12.2f`.
3. Format 1234567.891 in the Indian style (12,34,567.89).
4. What is the difference between `%n` and `\n`?

---

[⬅ Day 014](../Day-014-Keyboard-Input-Scanner-and-BufferedReader/README.md) · [🏠 Home](../README.md) · [Day 016 ➡](../Day-016-The-Math-Class-and-Number-Utilities/README.md)
