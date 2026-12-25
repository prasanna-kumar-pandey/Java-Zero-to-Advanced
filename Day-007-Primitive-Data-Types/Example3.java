// Day 007 · Primitive Data Types
// Floating-point surprises and silent integer overflow
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    public static void main(String[] args) {
        double a = 0.1 + 0.2;
        System.out.println("0.1 + 0.2 = " + a);
        System.out.println("equal to 0.3? " + (a == 0.3));
        System.out.println("close to 0.3? " + (Math.abs(a - 0.3) < 1e-9));

        float f = 16_777_216f;
        System.out.println("float 16777216 + 1 = " + (f + 1) + "  (float has only ~7 digits)");

        int big = Integer.MAX_VALUE;
        System.out.println("Integer.MAX_VALUE + 1 = " + (big + 1) + "  (wrapped around silently!)");
        try {
            Math.addExact(big, 1);
        } catch (ArithmeticException e) {
            System.out.println("Math.addExact detects it: " + e.getMessage());
        }
        long factorial20 = 1;
        for (int i = 2; i <= 20; i++) factorial20 *= i;
        System.out.println("20! needs a long: " + factorial20);
    }
}
