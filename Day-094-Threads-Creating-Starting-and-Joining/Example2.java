// Day 094 · Threads: Creating, Starting and Joining
// Splitting work across threads and joining the results
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    public static void main(String[] args) throws InterruptedException {
        int n = 40_000_000, parts = 4;
        long[] partial = new long[parts];
        Thread[] workers = new Thread[parts];
        long t0 = System.nanoTime();
        for (int p = 0; p < parts; p++) {
            final int id = p;
            workers[p] = new Thread(() -> {
                long sum = 0;
                for (int i = id; i < n; i += parts) sum += (long) i * i % 7;    // each thread takes every 4th number
                partial[id] = sum;                                             // each writes only its own slot
            });
            workers[p].start();
        }
        for (Thread w : workers) w.join();                                     // wait for all
        long total = 0;
        for (long s : partial) total += s;
        long t1 = System.nanoTime();

        long check = 0;
        for (int i = 0; i < n; i++) check += (long) i * i % 7;
        long t2 = System.nanoTime();
        System.out.println("parallel total " + total + ", single-thread total " + check + ", equal: " + (total == check));
        System.out.println("both timings measured: " + ((t1 - t0) > 0 && (t2 - t1) > 0));
    }
}
