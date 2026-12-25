// Day 095 · Race Conditions, synchronized and volatile
// A lost-update race and the synchronized fix
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    static class Counter {
        int unsafe = 0;
        int safe = 0;
        void incUnsafe() { unsafe++; }                    // read-modify-write: not atomic
        synchronized void incSafe() { safe++; }           // one thread at a time
    }

    public static void main(String[] args) throws InterruptedException {
        Counter c = new Counter();
        Runnable task = () -> {
            for (int i = 0; i < 200_000; i++) { c.incUnsafe(); c.incSafe(); }
        };
        Thread[] ts = new Thread[4];
        for (int i = 0; i < ts.length; i++) { ts[i] = new Thread(task); ts[i].start(); }
        for (Thread t : ts) t.join();
        System.out.println("expected       : 800000");
        System.out.println("synchronized   : " + c.safe);
        System.out.println("unsynchronized : " + (c.unsafe == 800_000 ? "800000 (lucky run)" : "less than 800000 -> updates were lost"));
    }
}
