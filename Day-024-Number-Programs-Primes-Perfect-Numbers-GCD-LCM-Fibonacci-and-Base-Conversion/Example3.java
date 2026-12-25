// Day 024 · Number Programs: Primes, Perfect Numbers, GCD, LCM, Fibonacci and Base Conversion
// Fibonacci with long and BigInteger, and base conversions
// Run: java Example3.java        (or: javac Example3.java && java Example3)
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
