// Day 004 · How Java Runs: Bytecode, the JVM and the JIT Compiler
// Watching the JIT compiler speed up a loop
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    static long sumOfSquares(int n) {
        long s = 0;
        for (int i = 1; i <= n; i++) s += (long) i * i;
        return s;
    }

    public static void main(String[] args) {
        // The same work done several times: later rounds are usually faster
        // because the JIT has compiled sumOfSquares to machine code.
        for (int round = 1; round <= 5; round++) {
            long start = System.nanoTime();
            long r = sumOfSquares(5_000_000);
            long micros = (System.nanoTime() - start) / 1000;
            System.out.println("round " + round + ": result " + r + " in " + micros + " microseconds");
        }
    }
}
