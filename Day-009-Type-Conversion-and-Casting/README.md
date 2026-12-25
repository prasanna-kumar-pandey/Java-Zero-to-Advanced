# Day 009 · Type Conversion and Casting

_Basics_

## Widening (automatic, safe)
```
byte → short → int → long → float → double
         char ↗
```
`int i = 'A';` (65), `long l = 100;`, `double d = 5;` — no cast needed.
(`long` → `float` is allowed but may lose precision.)

## Narrowing (explicit cast, may lose data)
```java
double d = 9.99;
int i = (int) d;        // 9: decimals dropped (not rounded)
int big = 300;
byte b = (byte) big;    // 44: high bits dropped
```

## Numeric promotion in expressions
- `byte`, `short`, `char` become `int` in arithmetic: `byte a = 10, b = 20; byte c = a + b;` is a **compile error** (`a + b` is int). Use `(byte) (a + b)`.
- If one operand is `long` → long; `float` → float; `double` → double.
- **Compound assignment** casts automatically: `byte x = 10; x += 5;` compiles (it means `x = (byte)(x + 5)`).

## Strings ↔ numbers
- String → number: `Integer.parseInt("42")`, `Double.parseDouble("3.5")`, `Long.parseLong`, `Boolean.parseBoolean`. Invalid text throws `NumberFormatException`.
- number → String: `String.valueOf(42)`, `Integer.toString(42)`, `"" + 42`.

## Rounding
`(int) x` truncates; `Math.round(x)` rounds (returns long for double); `Math.floor`, `Math.ceil`, `Math.rint`.

## Examples

### Example 1: Widening, narrowing and what is lost  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    public static void main(String[] args) {
        int i = 'A';                  // char -> int
        long l = i;                   // int -> long
        double d = l;                 // long -> double
        System.out.println("widening: " + i + " " + l + " " + d);

        double price = 99.99;
        int rupees = (int) price;
        System.out.println("(int) 99.99 = " + rupees + ", Math.round = " + Math.round(price));

        int big = 300;
        byte small = (byte) big;
        System.out.println("(byte) 300 = " + small + "  (300 - 256)");

        long huge = 9_876_543_210L;
        int cut = (int) huge;
        System.out.println("(int) 9876543210 = " + cut + "  (only the low 32 bits kept)");

        long precise = 123_456_789_123_456_789L;
        float approx = precise;       // allowed implicitly, but precision is lost
        System.out.println("long -> float: " + precise + " -> " + (long) approx);
    }
}
```

### Example 2: Numeric promotion and compound assignment  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    public static void main(String[] args) {
        byte a = 10, b = 20;
        // byte c = a + b;           compile error: possible lossy conversion from int to byte
        byte c = (byte) (a + b);
        System.out.println("c = " + c);

        short s = 1000;
        s += 5;                       // compiles: compound assignment includes a cast
        System.out.println("s = " + s);

        int total = 437, subjects = 5;
        System.out.println("int / int      = " + total / subjects);
        System.out.println("cast first     = " + (double) total / subjects);
        System.out.println("cast too late  = " + (double) (total / subjects));

        char ch = 'a';
        ch += 2;                      // still a char
        System.out.println("'a' + 2 = " + ch + ", but 'a' + 2 in an expression = " + ('a' + 2));
    }
}
```

### Example 3: Converting between Strings and numbers safely  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    static Integer tryParse(String text) {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static void main(String[] args) {
        String[] inputs = {"230", " 45 ", "12abc", "", "2147483648"};
        for (String in : inputs) {
            Integer v = tryParse(in);
            System.out.printf("%-14s -> %s%n", "\"" + in + "\"", v == null ? "invalid" : v.toString());
        }
        double d = Double.parseDouble("3.3e3");
        boolean b = Boolean.parseBoolean("TRUE");
        String s = String.valueOf(42) + Integer.toString(7) + 3.5;
        System.out.println(d + " " + b + " " + s);
    }
}
```

## Practice

1. Store 3.999 in an int with a cast and with `Math.round`. Explain the difference.
2. Why does `byte b = 10; b = b * 2;` fail, but `b *= 2;` compiles?
3. Read a number as text, convert it to int, and print an error message for invalid text.
4. What is printed by `System.out.println((char) 65 + (char) 66);`? Why not "AB"?

---

[⬅ Day 008](../Day-008-Literals-Constants-and-Number-Formats/README.md) · [🏠 Home](../README.md) · [Day 010 ➡](../Day-010-Arithmetic-Operators-Integer-Division-and-Overflow/README.md)
