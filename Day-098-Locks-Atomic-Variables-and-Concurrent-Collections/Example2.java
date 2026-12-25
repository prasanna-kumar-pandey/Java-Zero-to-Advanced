// Day 098 · Locks, Atomic Variables and Concurrent Collections
// AtomicInteger, compareAndSet and LongAdder
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.LongAdder;

public class Example2 {
    public static void main(String[] args) throws InterruptedException {
        AtomicInteger seats = new AtomicInteger(100);
        AtomicInteger booked = new AtomicInteger();
        LongAdder attempts = new LongAdder();
        AtomicReference<String> lastBooking = new AtomicReference<>("none");

        ExecutorService pool = Executors.newFixedThreadPool(8);
        for (int u = 0; u < 400; u++) {
            final int user = u;
            pool.submit(() -> {
                attempts.increment();
                while (true) {
                    int left = seats.get();
                    if (left == 0) return;                               // sold out
                    if (seats.compareAndSet(left, left - 1)) {           // succeeds only if nobody changed it meanwhile
                        booked.incrementAndGet();
                        lastBooking.set("user-" + user);
                        return;
                    }
                }
            });
        }
        pool.shutdown();
        pool.awaitTermination(5, TimeUnit.SECONDS);
        System.out.println("attempts " + attempts.sum() + ", booked " + booked.get() + ", seats left " + seats.get() + " (never negative)");
        System.out.println("last booking recorded: " + lastBooking.get().startsWith("user-"));
        System.out.println("updateAndGet doubles 21 -> " + new AtomicInteger(21).updateAndGet(x -> x * 2));
    }
}
