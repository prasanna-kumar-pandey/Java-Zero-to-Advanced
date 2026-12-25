// Day 024 · Number Programs: Primes, Perfect Numbers, GCD, LCM, Fibonacci and Base Conversion
// GCD, LCM, perfect and strong numbers
// Run: java Example2.java        (or: javac Example2.java && java Example2)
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
