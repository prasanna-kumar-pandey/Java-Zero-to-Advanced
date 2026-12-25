// Day 082 · Primitive Streams and Parallel Streams
// Parallel streams: speed-up and the shared state trap
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

public class Example2 {
    static boolean isPrime(long n) {
        if (n < 2) return false;
        for (long d = 2; d * d <= n; d++) if (n % d == 0) return false;
        return true;
    }

    public static void main(String[] args) {
        long t0 = System.nanoTime();
        long seq = LongStream.rangeClosed(1, 300_000).filter(Example2::isPrime).count();
        long t1 = System.nanoTime();
        long par = LongStream.rangeClosed(1, 300_000).parallel().filter(Example2::isPrime).count();
        long t2 = System.nanoTime();
        System.out.println("primes counted: sequential " + seq + ", parallel " + par + ", same: " + (seq == par));
        System.out.println("cores available: " + Runtime.getRuntime().availableProcessors() + " (parallel speed-up depends on them)");

        List<Integer> unsafe = new ArrayList<>();
        try {
            IntStream.range(0, 10_000).parallel().forEach(unsafe::add);      // ArrayList is not thread-safe
        } catch (RuntimeException e) {
            System.out.println("shared ArrayList crashed: " + e.getClass().getSimpleName());
        }
        System.out.println("unsafe list size " + (unsafe.size() == 10_000 ? "10000 (lucky this time)" : "is wrong: elements were lost"));
        List<Integer> safe = Collections.synchronizedList(new ArrayList<>());
        IntStream.range(0, 10_000).parallel().forEach(safe::add);
        List<Integer> best = IntStream.range(0, 10_000).parallel().boxed().toList();   // best: let the stream collect
        System.out.println("synchronized list size " + safe.size() + ", collected list size " + best.size() + ", times measured: " + ((t1 - t0) > 0 && (t2 - t1) > 0));
    }
}
