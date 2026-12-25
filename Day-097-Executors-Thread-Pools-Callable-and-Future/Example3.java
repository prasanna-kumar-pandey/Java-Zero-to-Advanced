// Day 097 · Executors, Thread Pools, Callable and Future
// Scheduled tasks: periodic sampling with a ScheduledExecutorService
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class Example3 {
    public static void main(String[] args) throws InterruptedException {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);
        List<String> samples = new CopyOnWriteArrayList<>();
        AtomicInteger tick = new AtomicInteger();

        ScheduledFuture<?> sampler = scheduler.scheduleAtFixedRate(() -> {
            int t = tick.incrementAndGet();
            samples.add(String.format("t%d=%.1fV", t, 230 + 5 * Math.sin(t)));
        }, 0, 20, TimeUnit.MILLISECONDS);

        scheduler.schedule(() -> System.out.println("one-shot report after 100 ms"), 100, TimeUnit.MILLISECONDS);
        Thread.sleep(210);
        sampler.cancel(false);
        scheduler.shutdown();
        scheduler.awaitTermination(1, TimeUnit.SECONDS);
        System.out.println("collected samples every 20 ms (about 10 expected): " + (samples.size() >= 5) + ", first three " + samples.subList(0, 3));
    }
}
