// Day 101 · Virtual Threads and Structured Thinking about Concurrency (Java 21)
// 10,000 blocking tasks: virtual threads vs a small platform pool
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.time.Duration;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class Example1 {
    static long run(ExecutorService ex, int tasks, AtomicInteger done) {
        long t0 = System.nanoTime();
        try (ex) {
            for (int i = 0; i < tasks; i++)
                ex.submit(() -> {
                    try { Thread.sleep(Duration.ofMillis(100)); } catch (InterruptedException e) { return; }   // simulated I/O wait
                    done.incrementAndGet();
                });
        }                                                       // waits for all tasks
        return (System.nanoTime() - t0) / 1_000_000;
    }

    public static void main(String[] args) {
        AtomicInteger d1 = new AtomicInteger(), d2 = new AtomicInteger();
        long virtualMs = run(Executors.newVirtualThreadPerTaskExecutor(), 10_000, d1);
        long platformMs = run(Executors.newFixedThreadPool(100), 1_000, d2);
        System.out.println("virtual : 10,000 tasks of 100 ms finished, all done = " + (d1.get() == 10_000) + ", took under 3 s = " + (virtualMs < 3000));
        System.out.println("platform: only 1,000 tasks with 100 threads, all done = " + (d2.get() == 1_000) + " (needs about 1 s: 10 rounds of 100 ms)");
        System.out.println("10,000 tasks on 100 platform threads would need about 10 s");
    }
}
