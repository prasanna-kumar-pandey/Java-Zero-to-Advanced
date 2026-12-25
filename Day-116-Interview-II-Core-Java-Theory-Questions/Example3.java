// Day 116 · Interview II: Core Java Theory Questions
// Concurrency theory demos: sleep vs wait and the volatile visibility idea
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    private final Object lock = new Object();
    private boolean ready = false;

    void demo() throws InterruptedException {
        Thread waiter = new Thread(() -> {
            synchronized (lock) {
                while (!ready) {
                    try { lock.wait(); } catch (InterruptedException e) { return; }     // releases the lock while waiting
                }
                System.out.println("  waiter: woke up because ready = true");
            }
        });
        waiter.start();
        Thread.sleep(50);
        synchronized (lock) {                                    // possible only because wait() released the lock
            System.out.println("  main got the lock while the waiter was waiting");
            ready = true;
            lock.notifyAll();
        }
        waiter.join();

        Thread sleeper = new Thread(() -> {
            synchronized (lock) {
                try { Thread.sleep(100); } catch (InterruptedException e) { return; }   // keeps the lock while sleeping
            }
        });
        sleeper.start();
        Thread.sleep(20);
        long t0 = System.nanoTime();
        synchronized (lock) { }                                  // must wait until the sleeper leaves
        System.out.println("  main waited about " + ((System.nanoTime() - t0) / 1_000_000 > 30 ? "until the sleeper released the lock" : "?"));
        sleeper.join();
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("wait(): releases the monitor, needs synchronized, woken by notify");
        System.out.println("sleep(): keeps any monitor it holds, wakes up after the time");
        new Example3().demo();
    }
}
