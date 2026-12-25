# Day 026 · Methods: Defining, Calling and Returning Values

_Methods_

## Anatomy of a method
```java
public static double area(double radius) {   // modifiers, return type, name, parameters
    return Math.PI * radius * radius;        // body
}
```
| Part | Meaning |
|------|---------|
| access modifier | `public`, `protected`, (package-private), `private` |
| `static` | belongs to the class; called as `ClassName.method()` (or directly inside the class) |
| return type | any type, or `void` |
| name | camelCase verb: `calculateBill`, `isPrime` |
| parameters | typed, comma separated; can be empty |

## Rules
- A non-void method must `return` a value on every path (the compiler checks).
- `return;` ends a void method early.
- Methods can be called before they appear in the file (no prototypes needed, unlike C).
- **Static** methods can be called without an object; **instance** methods need an object (`obj.method()`). From `main` (static) you can call static methods directly.

## Why methods
Reuse, readability (name a piece of logic), testing, and keeping each method short and focused on **one job**.

## Examples

### Example 1: Static methods with different signatures  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    static void printLine(int width) {
        System.out.println("=".repeat(width));
    }

    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int d = 2; (long) d * d <= n; d++)
            if (n % d == 0) return false;
        return true;
    }

    static double celsiusToFahrenheit(double c) {
        return c * 9 / 5 + 32;
    }

    static String initials(String fullName) {
        StringBuilder sb = new StringBuilder();
        for (String part : fullName.trim().split("\\s+")) sb.append(Character.toUpperCase(part.charAt(0)));
        return sb.toString();
    }

    public static void main(String[] args) {
        printLine(30);
        System.out.println("isPrime(97) = " + isPrime(97) + ", isPrime(91) = " + isPrime(91));
        System.out.println("37 C = " + celsiusToFahrenheit(37) + " F");
        System.out.println("initials = " + initials("prasanna kumar pandey"));
        printLine(30);
    }
}
```

### Example 2: Static vs instance methods  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    private double balance;                          // instance state

    void deposit(double amount) { balance += amount; }          // instance method: uses this object's balance
    double getBalance() { return balance; }

    static double simpleInterest(double p, double rate, double years) {   // static: needs no object
        return p * rate * years / 100;
    }

    public static void main(String[] args) {
        System.out.println("interest = " + simpleInterest(10_000, 7, 2));     // no object needed
        Example2 account = new Example2();                    // instance methods need an object
        account.deposit(5000);
        account.deposit(2500);
        System.out.println("balance = " + account.getBalance());
        // getBalance();   compile error: non-static method cannot be referenced from a static context
    }
}
```

### Example 3: Breaking a problem into small methods: a report card  ([`Example3.java`](Example3.java))

```java
public class Example3 {
    static int total(int[] marks) {
        int t = 0;
        for (int m : marks) t += m;
        return t;
    }

    static double percentage(int[] marks, int maxPerSubject) {
        return 100.0 * total(marks) / (marks.length * maxPerSubject);
    }

    static boolean passedAll(int[] marks, int passMark) {
        for (int m : marks) if (m < passMark) return false;
        return true;
    }

    static String division(double pct) {
        return pct >= 60 ? "First" : pct >= 45 ? "Second" : pct >= 33 ? "Third" : "None";
    }

    static void printReport(String name, int[] marks) {
        double pct = percentage(marks, 100);
        System.out.printf("%-8s total %3d  %6.2f%%  %-6s  division %s%n", name, total(marks), pct,
                passedAll(marks, 33) ? "PASS" : "FAIL", passedAll(marks, 33) ? division(pct) : "-");
    }

    public static void main(String[] args) {
        printReport("Arjun", new int[] {78, 82, 91, 67, 74});
        printReport("Bela", new int[] {45, 31, 60, 52, 49});
        printReport("Charu", new int[] {55, 48, 42, 61, 50});
    }
}
```

## Practice

1. Write `static int countVowels(String s)` and `static String reverse(String s)`.
2. Write a method that returns the larger of three numbers using a method for two numbers.
3. Write `static boolean isLeap(int year)` and use it to print all leap years from 1900 to 2100.
4. Turn the electricity bill calculation from an earlier day into a method.

---

[⬅ Day 025](../Day-025-Practice-Day-Games-and-Menu-Programs-with-Loops/README.md) · [🏠 Home](../README.md) · [Day 027 ➡](../Day-027-Parameters-Java-is-Always-Pass-by-Value/README.md)
