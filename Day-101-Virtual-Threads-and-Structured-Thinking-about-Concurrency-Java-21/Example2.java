// Day 101 · Virtual Threads and Structured Thinking about Concurrency (Java 21)
// Creating virtual threads directly and checking their properties
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.ArrayList;
import java.util.List;

public class Example2 {
    public static void main(String[] args) throws InterruptedException {
        Thread v = Thread.ofVirtual().name("meter-reader-", 1).start(() ->
            System.out.println("virtual? " + Thread.currentThread().isVirtual() + ", name " + Thread.currentThread().getName()));
        v.join();
        Thread p = Thread.ofPlatform().name("classic").start(() ->
            System.out.println("virtual? " + Thread.currentThread().isVirtual() + ", name " + Thread.currentThread().getName()));
        p.join();

        List<Thread> threads = new ArrayList<>();
        int[] results = new int[100_000];
        for (int i = 0; i < results.length; i++) {
            final int id = i;
            threads.add(Thread.startVirtualThread(() -> results[id] = id % 10));
        }
        for (Thread t : threads) t.join();
        long sum = 0;
        for (int r : results) sum += r;
        System.out.println("100,000 virtual threads started and joined, sum of results = " + sum);
        System.out.println("virtual threads are always daemon: " + v.isDaemon());
    }
}
