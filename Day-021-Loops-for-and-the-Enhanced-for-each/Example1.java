// Day 021 · Loops: for and the Enhanced for-each
// Counting loops and a series
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) System.out.print(i + " ");
        System.out.println();
        for (int i = 50; i >= 0; i -= 10) System.out.print(i + " ");
        System.out.println();
        for (int i = 1; i <= 1024; i *= 2) System.out.print(i + " ");
        System.out.println();

        double pi = 0;
        for (int k = 0; k < 1_000_000; k++)
            pi += (k % 2 == 0 ? 4.0 : -4.0) / (2 * k + 1);      // Leibniz series
        System.out.printf("pi from 1 million terms = %.6f%n", pi);

        long fact = 1;
        for (int i = 2; i <= 15; i++) fact *= i;
        System.out.println("15! = " + fact);
    }
}
