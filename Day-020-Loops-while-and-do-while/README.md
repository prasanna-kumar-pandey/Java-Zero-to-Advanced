# Day 020 · Loops: while and do-while

_Control Flow_

## while: check first
```java
while (condition) {
    // body runs 0 or more times
}
```
Use it when the number of repetitions is not known in advance: processing digits, reading input until a sentinel, waiting for a condition, numerical methods until a tolerance is reached.

## do-while: run first, then check
```java
do {
    // body runs at least once
} while (condition);
```
Typical uses: menus, "ask again until the input is valid", "play again?".

## Infinite loops
`while (true) { ... if (done) break; }` — common in servers and games; make sure there is a way out.

## Watch out
- Forgetting to update the loop variable → infinite loop (Ctrl + C to stop).
- `while (x != 0.3)` with doubles may never stop; compare with a tolerance.

## Examples

### Example 1: Digit problems with while: reverse, sum, Armstrong, palindrome  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    static boolean isArmstrong(int n) {
        int digits = String.valueOf(n).length(), sum = 0, t = n;
        while (t > 0) {
            sum += (int) Math.pow(t % 10, digits);
            t /= 10;
        }
        return sum == n;
    }

    public static void main(String[] args) {
        int n = 12_321, rev = 0, sum = 0, t = n;
        while (t > 0) {
            int d = t % 10;
            rev = rev * 10 + d;
            sum += d;
            t /= 10;
        }
        System.out.println(n + ": reversed " + rev + ", digit sum " + sum + ", palindrome " + (rev == n));

        System.out.print("Armstrong numbers below 10000:");
        int k = 1;
        while (k < 10_000) {
            if (isArmstrong(k)) System.out.print(" " + k);
            k++;
        }
        System.out.println();
    }
}
```

### Example 2: Square root by Newton's method until the error is tiny  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    public static void main(String[] args) {
        double n = 2.0, x = n, previous;
        int iterations = 0;
        do {
            previous = x;
            x = (x + n / x) / 2;                 // Newton-Raphson for x^2 = n
            iterations++;
            System.out.printf("iteration %d: %.15f%n", iterations, x);
        } while (Math.abs(x - previous) > 1e-12);
        System.out.printf("sqrt(%.1f) = %.15f after %d iterations (Math.sqrt: %.15f)%n", n, x, iterations, Math.sqrt(n));
    }
}
```

### Example 3: Menu with do-while and input validation  ([`Example3.java`](Example3.java))

```java
// Input: 5
// Input: 1 230
// Input: 2 0.85
// Input: 3
// Input: 0
import java.util.Scanner;

public class Example3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double voltage = 0, pf = 1;
        int choice;
        do {
            System.out.print("\n1 Set voltage  2 Set power factor  3 Show power for 10 A  0 Exit\nChoice: ");
            choice = in.hasNextInt() ? in.nextInt() : 0;
            switch (choice) {
                case 1 -> { voltage = in.nextDouble(); System.out.println("voltage = " + voltage + " V"); }
                case 2 -> {
                    double v = in.nextDouble();
                    if (v <= 0 || v > 1) System.out.println("power factor must be in (0, 1]");
                    else { pf = v; System.out.println("power factor = " + pf); }
                }
                case 3 -> System.out.printf("P = %.1f W%n", voltage * 10 * pf);
                case 0 -> System.out.println("bye");
                default -> System.out.println("invalid choice " + choice);
            }
        } while (choice != 0);
    }
}
```

## Practice

1. Find the number of digits of a long number using while.
2. Find the GCD of two numbers with Euclid's algorithm.
3. Keep asking for a password until it is at least 8 characters long (do-while).
4. Compute how many years it takes for Rs 10,000 at 7% interest to double.

---

[⬅ Day 019](../Day-019-The-switch-Statement-and-Switch-Expressions/README.md) · [🏠 Home](../README.md) · [Day 021 ➡](../Day-021-Loops-for-and-the-Enhanced-for-each/README.md)
