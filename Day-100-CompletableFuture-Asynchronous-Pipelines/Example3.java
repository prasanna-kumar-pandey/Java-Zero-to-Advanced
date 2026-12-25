// Day 100 · CompletableFuture: Asynchronous Pipelines
// Timeouts and anyOf: the fastest mirror wins
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

public class Example3 {
    static CompletableFuture<String> mirror(String name, long delayMs) {
        return CompletableFuture.supplyAsync(() -> {
            try { Thread.sleep(delayMs); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            return name;
        });
    }

    public static void main(String[] args) {
        CompletableFuture<Object> fastest = CompletableFuture.anyOf(mirror("mirror-mumbai", 150), mirror("mirror-delhi", 40), mirror("mirror-chennai", 300));
        System.out.println("downloaded from " + fastest.join());

        String withDefault = mirror("slow-server", 2000).completeOnTimeout("cached copy", 100, TimeUnit.MILLISECONDS).join();
        System.out.println("completeOnTimeout -> " + withDefault);

        String failed = mirror("slow-server", 2000).orTimeout(100, TimeUnit.MILLISECONDS)
            .exceptionally(e -> "gave up: " + e.getClass().getSimpleName()).join();
        System.out.println("orTimeout -> " + failed);
    }
}
