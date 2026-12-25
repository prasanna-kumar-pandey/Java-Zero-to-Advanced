# Day 018 · Decisions with if, else-if and Nested if

_Control Flow_

## Forms
```java
if (condition) { ... }
if (condition) { ... } else { ... }
if (c1) { ... } else if (c2) { ... } else { ... }
```
- The condition **must be boolean**: `if (x)` with an int does not compile (unlike C). That also makes `if (x = 5)` a compile error — one classic bug Java prevents.
- The first true branch runs; the rest are skipped. Put the most specific condition first.
- Always use braces; without them only one statement belongs to the `if`.
- An `else` belongs to the nearest `if` (dangling else).

## Comparing objects in conditions
Use `equals` for Strings (`if (role.equals("admin"))`), and put the constant first to avoid `NullPointerException`: `"admin".equals(role)`.

## Guard clauses
Instead of deep nesting, return early for invalid cases:
```java
if (amount <= 0) return "invalid";
if (amount > balance) return "insufficient";
// normal case here
```

## Examples

### Example 1: Grade calculator with an else-if ladder  ([`Example1.java`](Example1.java))

```java
// Input: 78.5
import java.util.Scanner;

public class Example1 {
    static String grade(double percent) {
        if (percent < 0 || percent > 100) return "INVALID";
        if (percent >= 90) return "O (Outstanding)";
        else if (percent >= 80) return "A+ (Excellent)";
        else if (percent >= 70) return "A (Very good)";
        else if (percent >= 60) return "B+ (Good)";
        else if (percent >= 50) return "B (Above average)";
        else if (percent >= 40) return "C (Pass)";
        else return "F (Fail)";
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Percentage: ");
        double p = in.nextDouble();
        System.out.println("\nGrade: " + grade(p));
        for (double t : new double[] {95, 81, 45.5, 39.9, 120})
            System.out.printf("%6.1f -> %s%n", t, grade(t));
    }
}
```

### Example 2: Nested if and guard clauses: an ATM withdrawal check  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    static String withdraw(double balance, double amount, boolean cardBlocked, int pinTries) {
        if (cardBlocked) return "card is blocked";
        if (pinTries >= 3) return "too many wrong PINs";
        if (amount <= 0 || amount % 100 != 0) return "amount must be a positive multiple of 100";
        if (amount > 20_000) return "daily limit is Rs 20,000";
        if (amount > balance - 500) return "insufficient balance (minimum Rs 500 must remain)";
        return "dispensed Rs " + (int) amount + ", new balance Rs " + (balance - amount);
    }

    public static void main(String[] args) {
        System.out.println(withdraw(12_000, 5_000, false, 0));
        System.out.println(withdraw(12_000, 5_050, false, 0));
        System.out.println(withdraw(12_000, 11_800, false, 0));
        System.out.println(withdraw(50_000, 25_000, false, 0));
        System.out.println(withdraw(50_000, 1_000, true, 0));
    }
}
```

### Example 3: Comparing Strings safely in conditions  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    static String access(String role) {
        if ("admin".equals(role)) return "full access";              // constant first: safe for null
        else if ("faculty".equalsIgnoreCase(role)) return "can edit marks";
        else if (role != null && role.startsWith("stud")) return "can view marks";
        else return "no access";
    }

    public static void main(String[] args) {
        String[] roles = {"admin", "FACULTY", "student", "guest", null};
        for (String r : roles) System.out.println(r + " -> " + access(r));
    }
}
```

## Practice

1. Classify a triangle from its three sides (equilateral, isosceles, scalene, invalid).
2. Compute income tax with slabs: 0% up to 4 L, 5% for 4–8 L, 10% for 8–12 L, 15% above.
3. Read a character and print whether it is a vowel, consonant, digit or symbol.
4. Why does `if (count = 0)` not compile in Java but compiles in C?

---

[⬅ Day 017](../Day-017-Practice-Day-Programs-with-Input-Output-and-Operators/README.md) · [🏠 Home](../README.md) · [Day 019 ➡](../Day-019-The-switch-Statement-and-Switch-Expressions/README.md)
