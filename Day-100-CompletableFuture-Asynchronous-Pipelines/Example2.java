// Day 100 · CompletableFuture: Asynchronous Pipelines
// thenCompose, allOf and error handling
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Example2 {
    static final Map<String, String> userToMeter = Map.of("u1", "EM-7", "u2", "EM-9", "u3", "EM-404");
    static final Map<String, Double> meterReading = Map.of("EM-7", 1520.5, "EM-9", 880.0);

    static CompletableFuture<String> findMeter(String user, ExecutorService ex) {
        return CompletableFuture.supplyAsync(() -> userToMeter.get(user), ex);
    }

    static CompletableFuture<Double> readMeter(String meter, ExecutorService ex) {
        return CompletableFuture.supplyAsync(() -> {
            Double r = meterReading.get(meter);
            if (r == null) throw new IllegalStateException("meter " + meter + " offline");
            return r;
        }, ex);
    }

    public static void main(String[] args) {
        try (ExecutorService ex = Executors.newFixedThreadPool(4)) {
            List<CompletableFuture<String>> jobs = List.of("u1", "u2", "u3").stream()
                .map(u -> findMeter(u, ex)
                    .thenCompose(m -> readMeter(m, ex))                       // async call depending on the first
                    .thenApply(r -> u + ": " + r + " kWh")
                    .exceptionally(e -> u + ": failed (" + e.getCause().getMessage() + ")"))
                .toList();
            CompletableFuture.allOf(jobs.toArray(new CompletableFuture<?>[0])).join();    // wait for all
            jobs.forEach(j -> System.out.println(j.join()));

            int zero = jobs.size() - 3;
            String handled = CompletableFuture.supplyAsync(() -> 10 / zero, ex)
                .handle((v, e) -> e == null ? "value " + v : "handled " + e.getCause().getClass().getSimpleName())
                .join();
            System.out.println(handled);
        }
    }
}
