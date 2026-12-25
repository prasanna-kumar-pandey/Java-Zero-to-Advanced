// Day 020 · Loops: while and do-while
// Digit problems with while: reverse, sum, Armstrong, palindrome
// Run: java Example1.java        (or: javac Example1.java && java Example1)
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
