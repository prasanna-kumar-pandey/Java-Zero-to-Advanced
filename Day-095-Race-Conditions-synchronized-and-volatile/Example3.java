// Day 095 · Race Conditions, synchronized and volatile
// volatile for a stop flag, and avoiding deadlock with lock ordering
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    static volatile boolean running = true;               // without volatile the loop might never see the change

    static void transfer(Object from, Object to, String label) {
        Object first = System.identityHashCode(from) < System.identityHashCode(to) ? from : to;   // fixed global order
        Object second = first == from ? to : from;
        synchronized (first) {
            synchronized (second) {
                // move money here
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread monitor = new Thread(() -> {
            long checks = 0;
            while (running) checks++;
            System.out.println("monitor stopped after the flag changed (" + (checks > 0 ? "many" : "no") + " checks)");
        });
        monitor.start();
        Thread.sleep(50);
        running = false;
        monitor.join();

        Object accA = new Object(), accB = new Object();
        Thread t1 = new Thread(() -> { for (int i = 0; i < 100_000; i++) transfer(accA, accB, "A->B"); });
        Thread t2 = new Thread(() -> { for (int i = 0; i < 100_000; i++) transfer(accB, accA, "B->A"); });
        t1.start(); t2.start();
        t1.join(2000); t2.join(2000);
        System.out.println("opposite transfers finished without deadlock: " + (!t1.isAlive() && !t2.isAlive()));
    }
}
