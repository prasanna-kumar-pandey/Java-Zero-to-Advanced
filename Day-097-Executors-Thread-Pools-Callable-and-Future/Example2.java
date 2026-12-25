// Day 097 · Executors, Thread Pools, Callable and Future
// invokeAll, exceptions inside tasks and timeouts
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class Example2 {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService pool = Executors.newFixedThreadPool(3);
        List<Callable<String>> checks = List.of(
            () -> "feeder-1 OK",
            () -> { throw new IllegalStateException("feeder-2 relay not responding"); },
            () -> { Thread.sleep(50); return "feeder-3 OK"; });
        for (Future<String> f : pool.invokeAll(checks)) {
            try {
                System.out.println(f.get());
            } catch (ExecutionException e) {
                System.out.println("task failed: " + e.getCause().getMessage());   // the real exception is the cause
            }
        }

        Future<String> slow = pool.submit(() -> { Thread.sleep(5_000); return "too late"; });
        try {
            slow.get(200, TimeUnit.MILLISECONDS);
        } catch (TimeoutException e) {
            System.out.println("timed out after 200 ms, cancelling: " + slow.cancel(true));
        } catch (ExecutionException e) {
            System.out.println("unexpected: " + e.getCause());
        }
        pool.shutdown();
        System.out.println("terminated: " + pool.awaitTermination(2, TimeUnit.SECONDS));
    }
}
