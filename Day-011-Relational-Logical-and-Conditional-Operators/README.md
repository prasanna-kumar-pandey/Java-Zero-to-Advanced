# Day 011 · Relational, Logical and Conditional Operators

_Basics_

## Relational operators
`== != < > <= >=` → result is `boolean`.
- For **primitives** `==` compares values.
- For **objects** `==` compares **references** (same object?). Use `.equals()` to compare contents — especially for Strings!

## Logical operators
| Operator | Meaning | Short-circuit? |
|----------|---------|----------------|
| `&&` | AND | yes: right side skipped if left is false |
| `||` | OR | yes: right side skipped if left is true |
| `!` | NOT | – |
| `&`, `|` | AND, OR on booleans | **no**: both sides always evaluated |
| `^` | XOR on booleans | – |

Short-circuiting is used for safety: `if (s != null && s.length() > 3)`.

## Conditional (ternary) operator
`condition ? valueIfTrue : valueIfFalse` — an expression, so it can be used in assignments and arguments.

## No chaining
`10 < x < 20` does not compile in Java (`boolean < int`). Write `x > 10 && x < 20`.

## Examples

### Example 1: Comparing primitives and comparing Strings correctly  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    public static void main(String[] args) {
        int a = 10, b = 20;
        System.out.println("a < b: " + (a < b) + ", a == b: " + (a == b) + ", a != b: " + (a != b));

        String s1 = "java";
        String s2 = "java";                       // same literal: same object from the string pool
        String s3 = new String("java");           // a NEW object with the same text
        System.out.println("s1 == s2      : " + (s1 == s2));
        System.out.println("s1 == s3      : " + (s1 == s3) + "  <- different objects!");
        System.out.println("s1.equals(s3) : " + s1.equals(s3) + "  <- compare contents with equals");
        System.out.println("\"JAVA\".equalsIgnoreCase(s1): " + "JAVA".equalsIgnoreCase(s1));
    }
}
```

### Example 2: Logical operators and short-circuit evaluation  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    static boolean check(String name, boolean result) {
        System.out.println("    evaluating " + name);
        return result;
    }

    public static void main(String[] args) {
        System.out.println("false && B:");
        if (check("A", false) && check("B", true)) { System.out.println("    yes"); }
        System.out.println("false & B (non-short-circuit):");
        if (check("A", false) & check("B", true)) { System.out.println("    yes"); }

        String name = null;
        if (name != null && name.length() > 3)          // safe: length() never called on null
            System.out.println("long name");
        else
            System.out.println("name is null or short");

        int attendance = 82;
        double cgpa = 8.1;
        boolean backlog = false;
        boolean eligible = attendance >= 75 && cgpa >= 7.0 && !backlog;
        System.out.println("placement eligible: " + eligible + ", XOR example: " + (true ^ false));
    }
}
```

### Example 3: The ternary operator  ([`Example3.java`](Example3.java))

```java
// Input: 14 27 9
import java.util.Scanner;

public class Example3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Three numbers: ");
        int a = in.nextInt(), b = in.nextInt(), c = in.nextInt();
        System.out.println();

        int max = a > b ? (a > c ? a : c) : (b > c ? b : c);
        System.out.println("largest = " + max);
        System.out.println(a + " is " + (a % 2 == 0 ? "even" : "odd"));

        int units = 250;
        double rate = units <= 100 ? 3.5 : units <= 200 ? 4.5 : 6.0;
        System.out.println("rate for " + units + " units = Rs " + rate);
    }
}
```

## Practice

1. Check whether a year is a leap year with one boolean expression.
2. Explain why `new String("a") == new String("a")` is false.
3. Rewrite `if (x > 0) y = 1; else y = -1;` with the ternary operator.
4. Write a condition that is true when exactly one of two switches is ON.

---

[⬅ Day 010](../Day-010-Arithmetic-Operators-Integer-Division-and-Overflow/README.md) · [🏠 Home](../README.md) · [Day 012 ➡](../Day-012-Bitwise-and-Shift-Operators/README.md)
