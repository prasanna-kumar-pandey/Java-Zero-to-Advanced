// Day 097 · Executors, Thread Pools, Callable and Future
// A fixed thread pool with Callable tasks and Futures
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Example1 {
    static long countPrimes(int from, int to) {
        long c = 0;
        outer:
        for (int n = Math.max(2, from); n < to; n++) {
            for (int d = 2; (long) d * d <= n; d++) if (n % d == 0) continue outer;
            c++;
        }
        return c;
    }

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        int limit = 2_000_000, chunks = 8;
        try (ExecutorService pool = Executors.newFixedThreadPool(4)) {
            List<Future<Long>> futures = new ArrayList<>();
            for (int i = 0; i < chunks; i++) {
                int from = i * limit / chunks, to = (i + 1) * limit / chunks;
                Callable<Long> task = () -> countPrimes(from, to);
                futures.add(pool.submit(task));
            }
            long total = 0;
            for (int i = 0; i < chunks; i++) {
                long part = futures.get(i).get();             // waits if not finished
                System.out.printf("chunk %d: %,d primes%n", i, part);
                total += part;
            }
            System.out.printf("primes below %,d: %,d%n", limit, total);
        }                                                       // close() = shutdown + wait
    }
}
