# Day 024 · Number Programs: Primes, Perfect Numbers, GCD, LCM, Fibonacci and Base Conversion

_Control Flow_

## Classic number problems
| Problem | Idea |
|---------|------|
| Prime test | divisors up to √n only |
| **Sieve of Eratosthenes** | all primes up to N by crossing out multiples: O(N log log N) |
| Perfect number | sum of proper divisors = n (6, 28, 496) |
| Strong number | sum of factorials of digits = n (145) |
| GCD | Euclid: gcd(a, b) = gcd(b, a % b) |
| LCM | a / gcd · b |
| Fibonacci | f(n) = f(n−1) + f(n−2); grows fast → use `long` or `BigInteger` |
| Prime factors | divide by 2, 3, 5, … while divisible |
| Base conversion | `Integer.toString(n, base)`, `Integer.parseInt(s, base)` or repeated division |

## Big numbers
`long` overflows after 92 Fibonacci numbers and 20!. `java.math.BigInteger` has no limit: `BigInteger.ONE.add(x)`, `multiply`, `pow`, `isProbablePrime`.

## Examples

### Example 1: Sieve of Eratosthenes, twin primes and prime factors  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    public static void main(String[] args) {
        int limit = 100;
        boolean[] composite = new boolean[limit + 1];
        for (int p = 2; (long) p * p <= limit; p++)
            if (!composite[p])
                for (int m = p * p; m <= limit; m += p) composite[m] = true;

        StringBuilder primes = new StringBuilder(), twins = new StringBuilder();
        for (int i = 2; i <= limit; i++) {
            if (!composite[i]) primes.append(i).append(' ');
            if (i + 2 <= limit && !composite[i] && !composite[i + 2]) twins.append("(").append(i).append(",").append(i + 2).append(") ");
        }
        System.out.println("primes: " + primes);
        System.out.println("twin primes: " + twins);

        int n = 9_699_690;
        StringBuilder f = new StringBuilder(n + " = ");
        for (int d = 2; (long) d * d <= n; d++)
            while (n % d == 0) { f.append(d).append(" x "); n /= d; }
        if (n > 1) f.append(n); else f.setLength(f.length() - 3);
        System.out.println(f);
    }
}
```

### Example 2: GCD, LCM, perfect and strong numbers  ([`Example2.java`](Example2.java))

```java
public class Example2 {
    static int gcd(int a, int b) { return b == 0 ? a : gcd(b, a % b); }

    static int factorial(int d) { int f = 1; for (int i = 2; i <= d; i++) f *= i; return f; }

    public static void main(String[] args) {
        int a = 84, b = 120;
        System.out.println("gcd(" + a + ", " + b + ") = " + gcd(a, b) + ", lcm = " + a / gcd(a, b) * b);

        System.out.print("perfect numbers below 10000:");
        for (int n = 2; n < 10_000; n++) {
            int sum = 1;
            for (int d = 2; d * d <= n; d++)
                if (n % d == 0) sum += d + (d != n / d ? n / d : 0);
            if (sum == n) System.out.print(" " + n);
        }
        System.out.print("\nstrong numbers below 100000:");
        for (int n = 1; n < 100_000; n++) {
            int sum = 0;
            for (int t = n; t > 0; t /= 10) sum += factorial(t % 10);
            if (sum == n) System.out.print(" " + n);
        }
        System.out.println();
    }
}
```

### Example 3: Fibonacci with long and BigInteger, and base conversions  ([`Example3.java`](Example3.java))

```java
import java.math.BigInteger;

public class Example3 {
    public static void main(String[] args) {
        long x = 0, y = 1;
        for (int i = 0; i < 90; i++) { long t = x + y; x = y; y = t; }
        System.out.println("fib(90) with long       = " + x);

        BigInteger p = BigInteger.ZERO, q = BigInteger.ONE;
        for (int i = 0; i < 200; i++) { BigInteger t = p.add(q); p = q; q = t; }
        System.out.println("fib(200) with BigInteger = " + p);
        System.out.println("100! has " + factorial(100).toString().length() + " digits");
        System.out.println("2^127 - 1 is prime? " + BigInteger.TWO.pow(127).subtract(BigInteger.ONE).isProbablePrime(50));

        int n = 2025;
        StringBuilder bin = new StringBuilder();
        for (int t = n; t > 0; t /= 2) bin.insert(0, t % 2);
        System.out.println(n + " in binary by hand = " + bin + ", library = " + Integer.toBinaryString(n)
                + ", base 7 = " + Integer.toString(n, 7) + ", back = " + Integer.parseInt(Integer.toString(n, 7), 7));
    }

    static BigInteger factorial(int n) {
        BigInteger f = BigInteger.ONE;
        for (int i = 2; i <= n; i++) f = f.multiply(BigInteger.valueOf(i));
        return f;
    }
}
```

## Practice

1. Print all palindromic primes below 1000.
2. Find the sum of all primes below 2 million with the sieve.
3. Print the first 30 numbers of the "happy numbers" sequence.
4. Convert a hexadecimal string to binary without library methods.

---

[⬅ Day 023](../Day-023-Pattern-Programs/README.md) · [🏠 Home](../README.md) · [Day 025 ➡](../Day-025-Practice-Day-Games-and-Menu-Programs-with-Loops/README.md)
