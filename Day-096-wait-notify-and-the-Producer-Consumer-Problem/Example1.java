// Day 096 · wait, notify and the Producer-Consumer Problem
// A bounded buffer built with wait and notifyAll
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.ArrayDeque;
import java.util.Queue;

public class Example1 {
    static class BoundedBuffer {
        private final Queue<Integer> items = new ArrayDeque<>();
        private final int capacity;
        BoundedBuffer(int capacity) { this.capacity = capacity; }

        synchronized void put(int x) throws InterruptedException {
            while (items.size() == capacity) wait();          // full: wait
            items.add(x);
            notifyAll();
        }

        synchronized int take() throws InterruptedException {
            while (items.isEmpty()) wait();                   // empty: wait
            int x = items.remove();
            notifyAll();
            return x;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        BoundedBuffer buf = new BoundedBuffer(3);
        long[] consumed = new long[1];
        Thread producer = new Thread(() -> {
            try { for (int i = 1; i <= 100; i++) buf.put(i); buf.put(-1); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        Thread consumer = new Thread(() -> {
            try {
                int x;
                while ((x = buf.take()) != -1) consumed[0] += x;   // -1 is the poison pill
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        producer.start(); consumer.start();
        producer.join(); consumer.join();
        System.out.println("sum of consumed items = " + consumed[0] + " (expected 5050)");
    }
}
