// Day 096 · wait, notify and the Producer-Consumer Problem
// BlockingQueue: a meter-reading pipeline with several consumers
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.DoubleAdder;

public class Example2 {
    record Reading(String meter, double kwh) { }
    static final Reading POISON = new Reading("STOP", 0);

    public static void main(String[] args) throws InterruptedException {
        BlockingQueue<Reading> queue = new ArrayBlockingQueue<>(10);
        DoubleAdder total = new DoubleAdder();
        AtomicInteger processed = new AtomicInteger();
        int consumers = 3;

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 300; i++) queue.put(new Reading("EM-" + (i % 30), i % 10 + 0.5));
                for (int c = 0; c < consumers; c++) queue.put(POISON);      // one pill per consumer
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        Thread[] workers = new Thread[consumers];
        for (int c = 0; c < consumers; c++) {
            workers[c] = new Thread(() -> {
                try {
                    for (Reading r = queue.take(); r != POISON; r = queue.take()) {
                        total.add(r.kwh());
                        processed.incrementAndGet();
                    }
                } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            });
            workers[c].start();
        }
        producer.start();
        producer.join();
        for (Thread w : workers) w.join();
        System.out.println("processed " + processed.get() + " readings, total " + total.sum() + " kWh");
    }
}
