# Day 007 · Primitive Data Types

_Basics_

## The eight primitive types
| Type | Size | Range / values | Default (fields) | Example |
|------|------|----------------|------------------|---------|
| `byte` | 8 bit | −128 … 127 | 0 | `byte b = 100;` |
| `short` | 16 bit | −32,768 … 32,767 | 0 | `short s = 30000;` |
| `int` | 32 bit | −2,147,483,648 … 2,147,483,647 | 0 | `int n = 1_000_000;` |
| `long` | 64 bit | ±9.22 × 10¹⁸ | 0L | `long l = 9_000_000_000L;` |
| `float` | 32 bit | ~±3.4 × 10³⁸, 6–7 digits | 0.0f | `float f = 3.14f;` |
| `double` | 64 bit | ~±1.8 × 10³⁰⁸, 15–16 digits | 0.0 | `double d = 3.14;` |
| `char` | 16 bit | 0 … 65,535 (a UTF-16 code unit) | '\u0000' | `char c = 'A';` |
| `boolean` | (JVM-defined) | `true` / `false` | false | `boolean ok = true;` |

Unlike C, the sizes are **the same on every platform**.

## Primitive vs reference types
- **Primitives** hold the value itself (fast, on the stack or inside objects).
- **Reference types** (classes, arrays, `String`, interfaces) hold a reference to an object on the heap; their default is `null`.
- Each primitive has a **wrapper class**: `Integer`, `Double`, `Character`, `Boolean`, … (with constants like `Integer.MAX_VALUE` and helper methods).

## Important points
- `boolean` is **not** a number: `if (1)` is a compile error.
- `char` is unsigned and Unicode: `'अ'` is a valid char.
- Floating point is approximate: `0.1 + 0.2 != 0.3`. Use `BigDecimal` for money.
- Integer overflow **wraps around silently**: `Integer.MAX_VALUE + 1 == Integer.MIN_VALUE`. Use `Math.addExact` to detect it.

## Examples

### Example 1: Sizes, ranges and default values  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    static byte b; static short s; static int i; static long l;
    static float f; static double d; static char c; static boolean flag;

    public static void main(String[] args) {
        System.out.printf("byte   %2d bits  %d .. %d%n", Byte.SIZE, Byte.MIN_VALUE, Byte.MAX_VALUE);
        System.out.printf("short  %2d bits  %d .. %d%n", Short.SIZE, Short.MIN_VALUE, Short.MAX_VALUE);
        System.out.printf("int    %2d bits  %d .. %d%n", Integer.SIZE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        System.out.printf("long   %2d bits  %d .. %d%n", Long.SIZE, Long.MIN_VALUE, Long.MAX_VALUE);
        System.out.printf("float  %2d bits  max %e%n", Float.SIZE, Float.MAX_VALUE);
        System.out.printf("double %2d bits  max %e%n", Double.SIZE, Double.MAX_VALUE);
        System.out.printf("char   %2d bits  %d .. %d%n", Character.SIZE, (int) Character.MIN_VALUE, (int) Character.MAX_VALUE);
        System.out.println("defaults: " + b + " " + s + " " + i + " " + l + " " + f + " " + d + " [" + (int) c + "] " + flag);
    }
}
```

### Example 2: char is a Unicode number; boolean is not a number  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    public static void main(String[] args) {
        char c = 'A';
        System.out.println(c + " has code " + (int) c);
        System.out.println("next letter: " + (char) (c + 1));
        char hindi = 'क';
        System.out.println(hindi + " has code " + (int) hindi + " (Unicode, not ASCII)");

        char digit = '7';
        int value = digit - '0';
        System.out.println("'" + digit + "' as a number: " + value + ", Character.getNumericValue: " + Character.getNumericValue(digit));

        boolean passed = 72 >= 40;
        System.out.println("passed = " + passed);
        // if (1) { }   compile error: int cannot be converted to boolean
    }
}
```

### Example 3: Floating-point surprises and silent integer overflow  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    public static void main(String[] args) {
        double a = 0.1 + 0.2;
        System.out.println("0.1 + 0.2 = " + a);
        System.out.println("equal to 0.3? " + (a == 0.3));
        System.out.println("close to 0.3? " + (Math.abs(a - 0.3) < 1e-9));

        float f = 16_777_216f;
        System.out.println("float 16777216 + 1 = " + (f + 1) + "  (float has only ~7 digits)");

        int big = Integer.MAX_VALUE;
        System.out.println("Integer.MAX_VALUE + 1 = " + (big + 1) + "  (wrapped around silently!)");
        try {
            Math.addExact(big, 1);
        } catch (ArithmeticException e) {
            System.out.println("Math.addExact detects it: " + e.getMessage());
        }
        long factorial20 = 1;
        for (int i = 2; i <= 20; i++) factorial20 *= i;
        System.out.println("20! needs a long: " + factorial20);
    }
}
```

## Practice

1. Which type would you use for: population of India, a phone number, a percentage, a single grade letter, a flag "isHosteller", a sensor reading?
2. Print 21! with `long`. Is it correct? Why not?
3. Print the Unicode code of every letter of your name.
4. Find the smallest positive `double` (`Double.MIN_VALUE`) and explain what it means.

---

[⬅ Day 006](../Day-006-Variables-Declaration-Initialization-Scope-and-var/README.md) · [🏠 Home](../README.md) · [Day 008 ➡](../Day-008-Literals-Constants-and-Number-Formats/README.md)
