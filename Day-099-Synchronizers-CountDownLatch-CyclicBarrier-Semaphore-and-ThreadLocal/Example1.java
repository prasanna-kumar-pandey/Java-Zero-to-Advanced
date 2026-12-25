// Day 099 · Synchronizers: CountDownLatch, CyclicBarrier, Semaphore and ThreadLocal
// CountDownLatch: wait for all services to start
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class Example1 {
    public static void main(String[] args) throws InterruptedException {
        List<String> services = List.of("database", "message-broker", "cache", "scada-gateway");
        CountDownLatch ready = new CountDownLatch(services.size());
        AtomicInteger order = new AtomicInteger();
        for (String s : services) {
            new Thread(() -> {
                try { Thread.sleep(20 + s.length() * 5L); } catch (InterruptedException e) { return; }
                order.incrementAndGet();
                ready.countDown();                      // one service is up
            }).start();
        }
        boolean all = ready.await(2, TimeUnit.SECONDS);   // main waits for the count to reach 0
        System.out.println("all " + order.get() + " services up: " + all + " -> accepting requests");
    }
}
