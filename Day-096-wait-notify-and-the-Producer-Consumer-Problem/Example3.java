// Day 096 · wait, notify and the Producer-Consumer Problem
// Taking turns: two threads printing odd and even numbers in order
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    private int next = 1;
    private final int max = 10;

    synchronized void print(boolean odd) throws InterruptedException {
        while (next <= max) {
            while (next <= max && (next % 2 == 1) != odd) wait();   // not my turn
            if (next > max) break;
            System.out.println(Thread.currentThread().getName() + ": " + next++);
            notifyAll();
        }
        notifyAll();
    }

    public static void main(String[] args) throws InterruptedException {
        Example3 printer = new Example3();
        Thread odd = new Thread(() -> { try { printer.print(true); } catch (InterruptedException e) { Thread.currentThread().interrupt(); } }, "odd ");
        Thread even = new Thread(() -> { try { printer.print(false); } catch (InterruptedException e) { Thread.currentThread().interrupt(); } }, "even");
        odd.start(); even.start();
        odd.join(); even.join();
    }
}
