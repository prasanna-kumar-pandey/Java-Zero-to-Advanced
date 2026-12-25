// Day 020 · Loops: while and do-while
// Square root by Newton's method until the error is tiny
// Run: java Example2.java        (or: javac Example2.java && java Example2)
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
