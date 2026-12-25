# Day 008 · Literals, Constants and Number Formats

_Basics_

## Literals
| Kind | Examples | Notes |
|------|----------|-------|
| Decimal | `100`, `-25`, `1_000_000` | underscores for readability (Java 7+) |
| Binary | `0b1010_1100` | Java 7+ |
| Octal | `017` (= 15) | leading 0 — careful! |
| Hexadecimal | `0xFF`, `0xCAFE_BABE` | |
| long | `9_000_000_000L` | `L` needed above the int range |
| float / double | `3.14f`, `2.5e3`, `1e-6`, `3.14d` | double by default |
| char | `'A'`, `'\n'`, `'₹'` | single quotes |
| String | `"hello"`, text blocks `"""..."""` | double quotes |
| boolean / null | `true`, `false`, `null` | |

## Constants with final
```java
final double GRAVITY = 9.81;            // local constant: cannot be reassigned
static final int MAX_STUDENTS = 60;     // class constant (the usual way)
```
- `final` variables must be assigned exactly once.
- A `final` **reference** cannot point to another object, but the object itself can still change (`final List<String> l` → `l.add()` is allowed).
- Compile-time constants (`static final` primitives/Strings with constant values) are inlined by the compiler and can be used as `case` labels.

## Converting numbers to other bases
`Integer.toBinaryString(n)`, `Integer.toHexString(n)`, `Integer.toOctalString(n)`, `Integer.toString(n, radix)`, and back with `Integer.parseInt("ff", 16)`.

## Examples

### Example 1: Integer literals in different bases  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    public static void main(String[] args) {
        int dec = 255, bin = 0b1111_1111, oct = 0377, hex = 0xFF;
        System.out.println(dec + " " + bin + " " + oct + " " + hex + " (all the same number)");
        System.out.println("careful: 010 = " + 010);

        long population = 1_428_627_663L;
        System.out.println("India's population (approx.): " + population);

        System.out.println("255 in binary " + Integer.toBinaryString(255) + ", hex " + Integer.toHexString(255)
                + ", octal " + Integer.toOctalString(255) + ", base 36 " + Integer.toString(255, 36));
        System.out.println("parse \"1011\" base 2 = " + Integer.parseInt("1011", 2) + ", \"ff\" base 16 = " + Integer.parseInt("ff", 16));
        System.out.println("2.5e3 = " + 2.5e3 + ", 1e-6 = " + 1e-6 + ", 3.0f = " + 3.0f);
    }
}
```

### Example 2: Constants with final and static final  ([`Example2.java`](Example2.java))

```java
import java.util.ArrayList;
import java.util.List;

public class Example2 {
    static final double SPEED_OF_LIGHT = 299_792_458;      // m/s
    static final double PLANCK = 6.626_070_15e-34;          // J s
    static final int GRID_FREQUENCY_HZ = 50;

    public static void main(String[] args) {
        final double wavelength = 550e-9;                   // green light, 550 nm
        double energy = PLANCK * SPEED_OF_LIGHT / wavelength;
        System.out.printf("Energy of a 550 nm photon = %.3e J%n", energy);
        System.out.printf("Period of the %d Hz grid = %.1f ms%n", GRID_FREQUENCY_HZ, 1000.0 / GRID_FREQUENCY_HZ);
        // wavelength = 600e-9;   compile error: cannot assign a value to final variable

        final List<String> phases = new ArrayList<>();
        phases.add("R"); phases.add("Y"); phases.add("B");   // allowed: the LIST changes, the reference doesn't
        System.out.println("phases: " + phases);
        // phases = new ArrayList<>();   compile error
    }
}
```

### Example 3: char literals, escapes and Unicode  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    public static void main(String[] args) {
        char rupee = '₹';
        char tab = '\t';
        char quote = '\'';
        char[] om = {'ॐ'};
        System.out.println("Price: " + rupee + "499" + tab + "(rupee sign is U+20B9)");
        System.out.println("Quote char: " + quote + ", Om: " + new String(om));
        System.out.println("'A' + 1 as int  = " + ('A' + 1));
        System.out.println("'A' + 1 as char = " + (char) ('A' + 1));
        System.out.println("\"A\" + 1         = " + "A" + 1 + "  (String concatenation!)");
    }
}
```

## Practice

1. Print 2025 in binary, octal and hex, then parse those strings back to an int.
2. Create constants for the charge of an electron and Avogadro's number, and compute the charge of one mole of electrons (Faraday constant).
3. Why does `"A" + 1 + 2` give `A12` but `'A' + 1 + 2` give `68`?
4. Declare a `final` array and change one of its elements. Is that allowed? Why?

---

[⬅ Day 007](../Day-007-Primitive-Data-Types/README.md) · [🏠 Home](../README.md) · [Day 009 ➡](../Day-009-Type-Conversion-and-Casting/README.md)
