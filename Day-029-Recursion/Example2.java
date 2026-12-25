// Day 029 · Recursion
// Memoization: from exponential to linear time
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.HashMap;
import java.util.Map;

public class Example2 {
    static long calls = 0;

    static long fibSlow(int n) {
        calls++;
        return n < 2 ? n : fibSlow(n - 1) + fibSlow(n - 2);
    }

    static final Map<Integer, Long> memo = new HashMap<>();

    static long fibMemo(int n) {
        calls++;
        if (n < 2) return n;
        Long cached = memo.get(n);
        if (cached != null) return cached;
        long value = fibMemo(n - 1) + fibMemo(n - 2);
        memo.put(n, value);
        return value;
    }

    public static void main(String[] args) {
        calls = 0;
        System.out.println("fibSlow(32) = " + fibSlow(32) + " with " + calls + " calls");
        calls = 0;
        System.out.println("fibMemo(32) = " + fibMemo(32) + " with " + calls + " calls");
        calls = 0;
        System.out.println("fibMemo(90) = " + fibMemo(90) + " with " + calls + " more calls");
    }
}
