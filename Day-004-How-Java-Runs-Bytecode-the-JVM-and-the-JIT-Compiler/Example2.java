// Day 004 · How Java Runs: Bytecode, the JVM and the JIT Compiler
// A run-time error (exception) and its stack trace
// Run: java Example2.java        (or: javac Example2.java && java Example2)
// Exit: 1
public class Example2 {
    static int average(int total, int count) {
        return total / count;              // throws ArithmeticException when count is 0
    }

    public static void main(String[] args) {
        System.out.println("average(90, 3) = " + average(90, 3));
        System.out.println("now dividing by zero...");
        System.out.println(average(90, 0)); // the program stops here with a stack trace (exit code 1)
    }
}
