# Day 013 · Assignment, Increment/Decrement and Operator Precedence

_Basics_

## Assignment operators
`=  +=  -=  *=  /=  %=  &=  |=  ^=  <<=  >>=  >>>=` — compound forms include an implicit cast to the left type. Assignment is an expression: `a = b = c = 0`.

## ++ and --
| Form | Value of the expression | Effect |
|------|------------------------|--------|
| `++x` | new value | increment first |
| `x++` | old value | increment after |

Unlike C, Java **defines** the order of evaluation (left to right), so `i = i++ + ++i` has a defined result — but it is still terrible code. Interview favourite: `int x = 5; x = x++;` leaves x = **5**.

## Precedence (high → low)
| Level | Operators |
|-------|-----------|
| postfix | `expr++ expr--` |
| unary | `++expr --expr + - ~ !` and casts |
| multiplicative | `* / %` |
| additive | `+ -` |
| shift | `<< >> >>>` |
| relational | `< > <= >= instanceof` |
| equality | `== !=` |
| bitwise | `&` then `^` then `|` |
| logical | `&&` then `||` |
| ternary | `? :` |
| assignment | `= += -= …` and lambda `->` |

Operands are evaluated **left to right**; assignment and ternary associate right to left. When in doubt, use parentheses.

## Examples

### Example 1: Pre and post increment, and the x = x++ puzzle  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    public static void main(String[] args) {
        int x = 5;
        int a = x++;          // a = 5, x = 6
        int b = ++x;          // x = 7, b = 7
        System.out.println("a = " + a + ", b = " + b + ", x = " + x);

        int y = 5;
        y = y++;              // y++ evaluates to 5, then y becomes 6, then the assignment stores 5
        System.out.println("after y = y++: y = " + y);

        int i = 1;
        int r = i++ + ++i;    // 1 + 3 (left to right: i becomes 2, then 3)
        System.out.println("i++ + ++i = " + r + ", i = " + i + "  (defined in Java, but avoid writing this)");

        int p, q, s;
        p = q = s = 42;
        System.out.println("chained assignment: " + p + " " + q + " " + s);
    }
}
```

### Example 2: Compound assignment includes a hidden cast  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    public static void main(String[] args) {
        int total = 10;
        total += 5;  total -= 3;  total *= 4;  total /= 6;  total %= 5;
        System.out.println("total = " + total);

        byte level = 120;
        level += 10;                  // (byte)(120 + 10) = -126: overflow hidden by the implicit cast
        System.out.println("byte 120 += 10 -> " + level);

        int bits = 1;
        bits <<= 4;
        bits |= 0b11;
        System.out.println("bits = " + Integer.toBinaryString(bits));
    }
}
```

### Example 3: Precedence in real formulas  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    public static void main(String[] args) {
        int a = 10, b = 4, c = 3;
        System.out.println("a + b * c       = " + (a + b * c));
        System.out.println("(a + b) * c     = " + ((a + b) * c));
        System.out.println("a / b * c       = " + (a / b * c) + "  (left to right)");
        System.out.println("a > b == b > c  = " + (a > b == b > c));
        System.out.println("a & 1 == 0 needs parentheses: " + ((a & 1) == 0));

        double A = 2, B = -7, C = 3;
        double d = B * B - 4 * A * C;
        System.out.println("roots: " + (-B + Math.sqrt(d)) / (2 * A) + ", " + (-B - Math.sqrt(d)) / (2 * A));
        System.out.println("wrong: " + (-B + Math.sqrt(d) / 2 * A));
    }
}
```

## Practice

1. Predict: `int x = 10; int y = x++ + x++ + ++x;` — then run it.
2. Predict: `5 + 3 * 2 - 8 / 4 % 3`.
3. Why does `byte b = 127; b++;` compile, and what is b afterwards?
4. Add parentheses to show how Java reads `a || b && c`.

---

[⬅ Day 012](../Day-012-Bitwise-and-Shift-Operators/README.md) · [🏠 Home](../README.md) · [Day 014 ➡](../Day-014-Keyboard-Input-Scanner-and-BufferedReader/README.md)
