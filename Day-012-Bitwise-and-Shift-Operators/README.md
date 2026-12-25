# Day 012 · Bitwise and Shift Operators

_Basics_

## Bitwise operators (on int and long)
| Operator | Name | 12 op 10 |
|----------|------|----------|
| `&` | AND | 8 |
| `|` | OR | 14 |
| `^` | XOR | 6 |
| `~` | NOT (complement) | `~12` = −13 |

## Shift operators
| Operator | Meaning |
|----------|---------|
| `<<` | left shift (× 2ⁿ) |
| `>>` | **signed** right shift: copies the sign bit (÷ 2ⁿ, rounding toward −∞) |
| `>>>` | **unsigned** right shift: fills with 0 (Java has no unsigned int type, so this operator exists) |

`-16 >> 2 = -4`, but `-16 >>> 28 = 15`.
Shift distances are taken modulo 32 for int (modulo 64 for long): `1 << 33 == 2`.

## Typical uses
Flags and permissions in one int, fast multiply/divide by powers of 2, hashing (`HashMap` uses `h ^ (h >>> 16)`), checking even/odd (`(n & 1) == 0`), colour components (ARGB), network masks, embedded protocols.

## Helpers
`Integer.bitCount`, `Integer.highestOneBit`, `Integer.numberOfTrailingZeros`, `Integer.reverse`, `Integer.rotateLeft`, `Integer.toBinaryString`.

## Examples

### Example 1: All bitwise and shift operators  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    static String bits(int x) {
        return String.format("%8s", Integer.toBinaryString(x & 0xFF)).replace(' ', '0');
    }

    public static void main(String[] args) {
        int a = 12, b = 10;
        System.out.println("a       = " + bits(a) + " (" + a + ")");
        System.out.println("b       = " + bits(b) + " (" + b + ")");
        System.out.println("a & b   = " + bits(a & b) + " (" + (a & b) + ")");
        System.out.println("a | b   = " + bits(a | b) + " (" + (a | b) + ")");
        System.out.println("a ^ b   = " + bits(a ^ b) + " (" + (a ^ b) + ")");
        System.out.println("~a      = " + (~a));
        System.out.println("a << 2  = " + (a << 2));
        System.out.println("a >> 2  = " + (a >> 2));
        System.out.println("-16 >> 2  = " + (-16 >> 2) + ", -16 >>> 28 = " + (-16 >>> 28));
        System.out.println("1 << 33 = " + (1 << 33) + "  (shift distance taken mod 32)");
    }
}
```

### Example 2: Permission flags stored in one int  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    static final int READ = 1;       // 001
    static final int WRITE = 1 << 1; // 010
    static final int EXECUTE = 1 << 2; // 100

    static String describe(int p) {
        return ((p & READ) != 0 ? "r" : "-") + ((p & WRITE) != 0 ? "w" : "-") + ((p & EXECUTE) != 0 ? "x" : "-");
    }

    public static void main(String[] args) {
        int perms = READ | WRITE;
        System.out.println("start      : " + describe(perms));
        perms |= EXECUTE;                       // grant
        System.out.println("grant x    : " + describe(perms));
        perms &= ~WRITE;                        // revoke
        System.out.println("revoke w   : " + describe(perms));
        perms ^= READ;                          // toggle
        System.out.println("toggle r   : " + describe(perms));
        System.out.println("has execute? " + ((perms & EXECUTE) == EXECUTE));
    }
}
```

### Example 3: Colours, hashing and Integer bit helpers  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    public static void main(String[] args) {
        int argb = 0xFF1E90FF;                   // a colour: alpha, red, green, blue
        int red = (argb >> 16) & 0xFF, green = (argb >> 8) & 0xFF, blue = argb & 0xFF;
        System.out.println("R=" + red + " G=" + green + " B=" + blue);
        int packed = (0xFF << 24) | (255 << 16) | (165 << 8);   // orange
        System.out.printf("orange = 0x%08X%n", packed);

        int n = 0b1011_0100;
        System.out.println("bitCount=" + Integer.bitCount(n) + ", highestOneBit=" + Integer.highestOneBit(n)
                + ", trailingZeros=" + Integer.numberOfTrailingZeros(n) + ", isPowerOf2(64)=" + (Integer.bitCount(64) == 1));

        int h = "Kurukshetra".hashCode();
        System.out.println("hashCode = " + h + ", spread like HashMap: " + (h ^ (h >>> 16)));
        int x = 7, y = 9;
        x ^= y; y ^= x; x ^= y;                  // swap without a temporary
        System.out.println("swapped: x=" + x + " y=" + y);
    }
}
```

## Practice

1. Check whether a number is a power of two using `n & (n - 1)`.
2. Count the 1 bits of a number without `Integer.bitCount`.
3. Store 8 on/off settings in one `int` and write methods to set, clear and test a setting.
4. Explain the difference between `>>` and `>>>` for −1.

---

[⬅ Day 011](../Day-011-Relational-Logical-and-Conditional-Operators/README.md) · [🏠 Home](../README.md) · [Day 013 ➡](../Day-013-Assignment-Increment-Decrement-and-Operator-Precedence/README.md)
