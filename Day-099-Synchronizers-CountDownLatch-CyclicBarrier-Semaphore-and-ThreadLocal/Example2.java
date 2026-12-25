// Day 099 · Synchronizers: CountDownLatch, CyclicBarrier, Semaphore and ThreadLocal
// CyclicBarrier: a simulation where all workers finish each step together
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

public class Example2 {
    public static void main(String[] args) throws InterruptedException {
        int buses = 3, steps = 4;
        double[] voltage = {1.0, 1.0, 1.0};
        double[] next = new double[buses];
        CyclicBarrier barrier = new CyclicBarrier(buses, () -> {          // runs once per step, after all arrive
            System.arraycopy(next, 0, voltage, 0, buses);
            System.out.printf("  step done: V = [%.4f, %.4f, %.4f]%n", voltage[0], voltage[1], voltage[2]);
        });
        Thread[] ts = new Thread[buses];
        for (int b = 0; b < buses; b++) {
            final int bus = b;
            ts[b] = new Thread(() -> {
                try {
                    for (int s = 0; s < steps; s++) {
                        double load = 0.02 * (bus + 1);
                        double neighbours = (voltage[(bus + 1) % buses] + voltage[(bus + 2) % buses]) / 2;
                        next[bus] = 0.5 * neighbours + 0.5 - load;     // toy relaxation update
                        barrier.await();                                // wait for the other buses
                    }
                } catch (InterruptedException | BrokenBarrierException e) { Thread.currentThread().interrupt(); }
            });
            ts[b].start();
        }
        for (Thread t : ts) t.join();
        System.out.println("all buses completed " + steps + " synchronized steps");
    }
}
