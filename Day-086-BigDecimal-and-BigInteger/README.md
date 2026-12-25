# Day 086 · BigDecimal and BigInteger

_Useful Java APIs_

## Why BigDecimal?
`double` is binary floating point: `0.1 + 0.2 = 0.30000000000000004`. For **money**, use `BigDecimal` (exact decimal arithmetic):
```java
BigDecimal price = new BigDecimal("19.99");        // ALWAYS from a String (or BigDecimal.valueOf(double))
BigDecimal total = price.multiply(BigDecimal.valueOf(3)).setScale(2, RoundingMode.HALF_UP);
```
- Immutable: every operation returns a new object (`add`, `subtract`, `multiply`, `divide`, `pow`, `negate`, `abs`).
- `divide` needs a scale and rounding mode if the result doesn't terminate (1/3), otherwise `ArithmeticException`.
- Compare with `compareTo` (`equals` also compares the scale: 2.0 ≠ 2.00).
- `RoundingMode`: HALF_UP (school rounding), HALF_EVEN (banker's), DOWN, UP, CEILING, FLOOR.

## BigInteger
Arbitrary-size integers: `add`, `multiply`, `pow`, `mod`, `modPow` (cryptography), `gcd`, `isProbablePrime`, `nextProbablePrime`, `bitLength`.

## Examples

### Example 1: double vs BigDecimal for money  ([`Example1.java`](Example1.java))

```java
import java.math.BigDecimal;
import java.math.RoundingMode;

public class Example1 {
    public static void main(String[] args) {
        double d = 0;
        for (int i = 0; i < 10; i++) d += 0.1;
        System.out.println("double: 0.1 added 10 times = " + d);

        BigDecimal b = BigDecimal.ZERO;
        for (int i = 0; i < 10; i++) b = b.add(new BigDecimal("0.1"));
        System.out.println("BigDecimal: " + b);

        System.out.println("new BigDecimal(0.1) = " + new BigDecimal(0.1) + "  <- never construct from a double");
        System.out.println("BigDecimal.valueOf(0.1) = " + BigDecimal.valueOf(0.1));

        BigDecimal a1 = new BigDecimal("2.0"), a2 = new BigDecimal("2.00");
        System.out.println("2.0 equals 2.00? " + a1.equals(a2) + ", compareTo == 0? " + (a1.compareTo(a2) == 0));
        try {
            BigDecimal.ONE.divide(BigDecimal.valueOf(3));
        } catch (ArithmeticException e) {
            System.out.println("1/3 without rounding: " + e.getMessage());
        }
        System.out.println("1/3 to 4 places: " + BigDecimal.ONE.divide(BigDecimal.valueOf(3), 4, RoundingMode.HALF_UP));
    }
}
```

### Example 2: A GST invoice and a loan schedule with BigDecimal  ([`Example2.java`](Example2.java))

```java
import java.math.BigDecimal;
import java.math.RoundingMode;

public class Example2 {
    static BigDecimal money(String s) { return new BigDecimal(s); }

    public static void main(String[] args) {
        String[][] items = {{"Smart meter", "2", "3499.50", "18"}, {"Solar charge controller", "1", "5899.00", "12"}, {"Cable tray (m)", "15", "212.75", "18"}};
        BigDecimal net = BigDecimal.ZERO, tax = BigDecimal.ZERO;
        for (String[] it : items) {
            BigDecimal line = money(it[2]).multiply(new BigDecimal(it[1]));
            BigDecimal gst = line.multiply(new BigDecimal(it[3])).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
            net = net.add(line);
            tax = tax.add(gst);
            System.out.printf("%-24s %2s x %9s = %10s  GST %2s%% %9s%n", it[0], it[1], it[2], line.setScale(2, RoundingMode.HALF_UP), it[3], gst);
        }
        System.out.println("net " + net.setScale(2, RoundingMode.HALF_UP) + " + GST " + tax + " = " + net.add(tax).setScale(2, RoundingMode.HALF_UP));

        BigDecimal balance = money("200000"), monthlyRate = money("0.0075"), emi = money("6360.20");
        for (int m = 1; m <= 3; m++) {
            BigDecimal interest = balance.multiply(monthlyRate).setScale(2, RoundingMode.HALF_UP);
            BigDecimal principal = emi.subtract(interest);
            balance = balance.subtract(principal);
            System.out.printf("month %d: interest %8s principal %8s balance %10s%n", m, interest, principal, balance);
        }
    }
}
```

### Example 3: BigInteger: huge numbers, primes and modular arithmetic  ([`Example3.java`](Example3.java))

```java
import java.math.BigInteger;

public class Example3 {
    public static void main(String[] args) {
        BigInteger f = BigInteger.ONE;
        for (int i = 2; i <= 50; i++) f = f.multiply(BigInteger.valueOf(i));
        System.out.println("50! = " + f + " (" + f.bitLength() + " bits)");

        BigInteger two64 = BigInteger.TWO.pow(64);
        System.out.println("2^64 = " + two64 + ", Long.MAX_VALUE + 1 = " + BigInteger.valueOf(Long.MAX_VALUE).add(BigInteger.ONE));
        System.out.println("gcd(2^64, 10^18) = " + two64.gcd(BigInteger.TEN.pow(18)));

        BigInteger p = new BigInteger("1000000007");
        System.out.println(p + " is prime? " + p.isProbablePrime(30) + ", next prime " + p.nextProbablePrime());

        BigInteger pr = BigInteger.valueOf(61), q = BigInteger.valueOf(53);      // tiny RSA demo
        BigInteger n = pr.multiply(q), phi = pr.subtract(BigInteger.ONE).multiply(q.subtract(BigInteger.ONE));
        BigInteger e = BigInteger.valueOf(17), d = e.modInverse(phi);
        BigInteger message = BigInteger.valueOf(65);
        BigInteger cipher = message.modPow(e, n);
        System.out.println("RSA: n=" + n + " d=" + d + ", encrypt 65 -> " + cipher + ", decrypt -> " + cipher.modPow(d, n));
    }
}
```

## Practice

1. Compute compound interest on Rs 1,00,000 at 7.1% for 15 years with BigDecimal, rounding to paise.
2. Split a bill of Rs 1000 among 3 people so the shares add up exactly.
3. Find the sum of the digits of 2^1000 with BigInteger.
4. Why does `new BigDecimal(0.1)` give a long number?

---

[⬅ Day 085](../Day-085-Date-and-Time-the-java-time-API/README.md) · [🏠 Home](../README.md) · [Day 087 ➡](../Day-087-Random-UUID-Objects-System-and-Runtime/README.md)
