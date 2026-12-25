// Day 086 · BigDecimal and BigInteger
// BigInteger: huge numbers, primes and modular arithmetic
// Run: java Example3.java        (or: javac Example3.java && java Example3)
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
