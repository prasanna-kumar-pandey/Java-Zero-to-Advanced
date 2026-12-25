// Day 006 · Variables: Declaration, Initialization, Scope and var
// Scope of variables in blocks and loops
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    public static void main(String[] args) {
        int total = 0;
        for (int i = 1; i <= 5; i++) {        // i exists only inside the loop
            int square = i * i;               // square exists only in one iteration
            total += square;
        }
        // System.out.println(i);             compile error: cannot find symbol i
        System.out.println("sum of squares 1..5 = " + total);

        {
            int temp = 42;                    // a block of its own
            System.out.println("temp inside block = " + temp);
        }
        // int total = 5;                     compile error: total is already defined (no shadowing of locals)
    }
}
