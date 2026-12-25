// Day 098 · Locks, Atomic Variables and Concurrent Collections
// ConcurrentHashMap and CopyOnWriteArrayList
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Example3 {
    public static void main(String[] args) throws InterruptedException {
        String[] log = ("GET /home GET /java POST /login GET /home GET /python GET /java GET /home POST /login GET /java").split(" (?=GET|POST)");
        Map<String, Integer> hits = new ConcurrentHashMap<>();
        List<String> listeners = new CopyOnWriteArrayList<>(List.of("dashboard", "alerts"));

        ExecutorService pool = Executors.newFixedThreadPool(4);
        for (int copy = 0; copy < 1000; copy++)
            for (String line : log) pool.submit(() -> hits.merge(line, 1, Integer::sum));   // atomic per key
        pool.submit(() -> listeners.add("audit"));                                          // safe while others iterate
        pool.shutdown();
        pool.awaitTermination(10, TimeUnit.SECONDS);

        System.out.println("hits: " + new TreeMap<>(hits));
        for (String l : listeners) if (l.equals("dashboard")) listeners.add("late-joiner");   // no ConcurrentModificationException
        System.out.println("listeners: " + listeners);
    }
}
