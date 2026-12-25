// Day 013 · Assignment, Increment/Decrement and Operator Precedence
// Pre and post increment, and the x = x++ puzzle
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    public static void main(String[] args) {
        int x = 5;
        int a = x++;          // a = 5, x = 6
        int b = ++x;          // x = 7, b = 7
        System.out.println("a = " + a + ", b = " + b + ", x = " + x);

        int y = 5;
        y = y++;              // y++ evaluates to 5, then y becomes 6, then the assignment stores 5
        System.out.println("after y = y++: y = " + y);

        int i = 1;
        int r = i++ + ++i;    // 1 + 3 (left to right: i becomes 2, then 3)
        System.out.println("i++ + ++i = " + r + ", i = " + i + "  (defined in Java, but avoid writing this)");

        int p, q, s;
        p = q = s = 42;
        System.out.println("chained assignment: " + p + " " + q + " " + s);
    }
}
