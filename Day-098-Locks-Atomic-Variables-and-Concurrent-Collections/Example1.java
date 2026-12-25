// Day 098 · Locks, Atomic Variables and Concurrent Collections
// ReentrantLock with tryLock and a ReadWriteLock cache
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class Example1 {
    static final ReentrantLock printerLock = new ReentrantLock();

    static class TariffCache {
        private final Map<String, Double> rates = new HashMap<>();
        private final ReadWriteLock rw = new ReentrantReadWriteLock();
        Double get(String k) { rw.readLock().lock(); try { return rates.get(k); } finally { rw.readLock().unlock(); } }
        void put(String k, double v) { rw.writeLock().lock(); try { rates.put(k, v); } finally { rw.writeLock().unlock(); } }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread holder = new Thread(() -> {
            printerLock.lock();
            try { Thread.sleep(300); } catch (InterruptedException ignored) { } finally { printerLock.unlock(); }
        });
        holder.start();
        Thread.sleep(50);
        boolean got = printerLock.tryLock(100, TimeUnit.MILLISECONDS);     // don't wait forever
        System.out.println("got the printer within 100 ms? " + got + " -> do something else");
        holder.join();
        if (printerLock.tryLock()) {
            try { System.out.println("now the lock is free, holds count " + printerLock.getHoldCount()); } finally { printerLock.unlock(); }
        }

        TariffCache cache = new TariffCache();
        cache.put("domestic", 4.5);
        Thread[] readers = new Thread[4];
        double[] sums = new double[4];
        for (int i = 0; i < 4; i++) {
            final int id = i;
            readers[i] = new Thread(() -> { for (int k = 0; k < 10_000; k++) sums[id] += cache.get("domestic"); });
            readers[i].start();
        }
        for (Thread r : readers) r.join();
        System.out.println("readers shared the read lock, each summed " + sums[0]);
    }
}
