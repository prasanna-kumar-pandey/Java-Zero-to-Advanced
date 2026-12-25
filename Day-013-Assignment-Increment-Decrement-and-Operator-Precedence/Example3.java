// Day 013 · Assignment, Increment/Decrement and Operator Precedence
// Precedence in real formulas
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    public static void main(String[] args) {
        int a = 10, b = 4, c = 3;
        System.out.println("a + b * c       = " + (a + b * c));
        System.out.println("(a + b) * c     = " + ((a + b) * c));
        System.out.println("a / b * c       = " + (a / b * c) + "  (left to right)");
        System.out.println("a > b == b > c  = " + (a > b == b > c));
        System.out.println("a & 1 == 0 needs parentheses: " + ((a & 1) == 0));

        double A = 2, B = -7, C = 3;
        double d = B * B - 4 * A * C;
        System.out.println("roots: " + (-B + Math.sqrt(d)) / (2 * A) + ", " + (-B - Math.sqrt(d)) / (2 * A));
        System.out.println("wrong: " + (-B + Math.sqrt(d) / 2 * A));
    }
}
