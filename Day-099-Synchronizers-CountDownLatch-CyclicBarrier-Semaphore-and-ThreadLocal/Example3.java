// Day 099 · Synchronizers: CountDownLatch, CyclicBarrier, Semaphore and ThreadLocal
// Semaphore limits concurrent users, ThreadLocal gives each thread its own data
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class Example3 {
    static final Semaphore chargers = new Semaphore(3);          // only 3 EV chargers
    static final AtomicInteger inUse = new AtomicInteger(), maxSeen = new AtomicInteger();
    static final ThreadLocal<StringBuilder> threadLog = ThreadLocal.withInitial(StringBuilder::new);

    public static void main(String[] args) throws InterruptedException {
        ExecutorService pool = Executors.newFixedThreadPool(8);
        for (int car = 1; car <= 12; car++) {
            final int id = car;
            pool.submit(() -> {
                try {
                    chargers.acquire();
                    try {
                        int now = inUse.incrementAndGet();
                        maxSeen.accumulateAndGet(now, Math::max);
                        threadLog.get().append("car").append(id).append(' ');      // per-thread, no locking needed
                        Thread.sleep(20);
                        inUse.decrementAndGet();
                    } finally {
                        chargers.release();
                    }
                } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
                finally { threadLog.remove(); }                                    // important in pools
            });
        }
        pool.shutdown();
        pool.awaitTermination(5, TimeUnit.SECONDS);
        System.out.println("12 cars charged; the most charging at the same time: " + maxSeen.get() + " (limit 3)");
    }
}
