# Day 010 · Arithmetic Operators, Integer Division and Overflow

_Basics_

## Operators
| Operator | Meaning | 17 op 5 |
|----------|---------|---------|
| `+` | addition (also String concatenation) | 22 |
| `-` | subtraction | 12 |
| `*` | multiplication | 85 |
| `/` | division | **3** for ints |
| `%` | remainder | 2 |

## Integer division and remainder
- int / int truncates toward zero: `-7 / 2 = -3`.
- `%` takes the sign of the left operand: `-7 % 3 = -1`. For a always-positive modulus use `Math.floorMod(-7, 3) = 2`.
- `%` also works on doubles: `10.5 % 3 = 1.5`.

## Division by zero
- integers: `ArithmeticException: / by zero`
- floating point: `Infinity`, `-Infinity` or `NaN` (no exception!). Check with `Double.isInfinite`, `Double.isNaN`.

## Overflow
Integer arithmetic wraps around silently. Use `long`, or `Math.addExact`, `Math.multiplyExact`, `Math.toIntExact` to get an exception instead, or `BigInteger` for unlimited size.

## + with Strings
If either operand is a String, `+` concatenates: `"Total: " + 5 + 3` → `Total: 53`, but `"Total: " + (5 + 3)` → `Total: 8`. Evaluation is left to right: `5 + 3 + " total"` → `8 total`.

## Examples

### Example 1: All arithmetic operators, integer division and floorMod  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    public static void main(String[] args) {
        int a = 17, b = 5;
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b) + "   (integer division)");
        System.out.println("a % b = " + (a % b));
        System.out.println("a / 5.0 = " + (a / 5.0));
        System.out.println("-7 / 2 = " + (-7 / 2) + ", -7 % 3 = " + (-7 % 3) + ", Math.floorMod(-7, 3) = " + Math.floorMod(-7, 3));
        System.out.println("10.5 % 3 = " + (10.5 % 3));

        int hour = 22, add = 5;
        System.out.println("22:00 + 5 hours = " + (hour + add) % 24 + ":00 (clock arithmetic with %)");
    }
}
```

### Example 2: Division by zero: integers vs doubles  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    public static void main(String[] args) {
        System.out.println("10.0 / 0  = " + (10.0 / 0));
        System.out.println("-10.0 / 0 = " + (-10.0 / 0));
        System.out.println("0.0 / 0   = " + (0.0 / 0));
        double r = Math.sqrt(-1);
        System.out.println("sqrt(-1) is NaN? " + Double.isNaN(r));
        System.out.println("NaN == NaN? " + (r == r) + "  (NaN is never equal to anything)");

        int zero = 0;
        try {
            System.out.println(10 / zero);
        } catch (ArithmeticException e) {
            System.out.println("10 / 0 with ints throws: " + e.getMessage());
        }
    }
}
```

### Example 3: Splitting amounts and String concatenation order  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    public static void main(String[] args) {
        int totalSeconds = 100_000;
        System.out.printf("%d s = %d days %d h %d min %d s%n", totalSeconds,
                totalSeconds / 86_400, totalSeconds % 86_400 / 3600, totalSeconds % 3600 / 60, totalSeconds % 60);

        int amount = 2780;
        int[] notes = {2000, 500, 200, 100, 50, 20, 10};
        StringBuilder sb = new StringBuilder("Rs " + amount + " =");
        for (int note : notes) {
            if (amount >= note) {
                sb.append(" ").append(amount / note).append("x").append(note);
                amount %= note;
            }
        }
        System.out.println(sb);

        System.out.println("Total: " + 5 + 3);
        System.out.println("Total: " + (5 + 3));
        System.out.println(5 + 3 + " total");
    }
}
```

## Practice

1. Convert a number of minutes into weeks, days, hours and minutes.
2. Compute the average of three integer marks correctly as a double.
3. What does `int x = Integer.MAX_VALUE; x++;` give? Use `Math.incrementExact` to catch it.
4. Find the last digit, the second-last digit and the sum of the digits of 4721 using `/` and `%`.

---

[⬅ Day 009](../Day-009-Type-Conversion-and-Casting/README.md) · [🏠 Home](../README.md) · [Day 011 ➡](../Day-011-Relational-Logical-and-Conditional-Operators/README.md)
