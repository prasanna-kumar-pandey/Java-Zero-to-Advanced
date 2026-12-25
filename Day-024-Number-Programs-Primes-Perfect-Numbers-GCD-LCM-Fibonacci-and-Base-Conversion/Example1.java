// Day 024 · Number Programs: Primes, Perfect Numbers, GCD, LCM, Fibonacci and Base Conversion
// Sieve of Eratosthenes, twin primes and prime factors
// Run: java Example1.java        (or: javac Example1.java && java Example1)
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
