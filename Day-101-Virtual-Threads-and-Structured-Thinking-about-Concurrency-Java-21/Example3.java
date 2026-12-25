// Day 101 · Virtual Threads and Structured Thinking about Concurrency (Java 21)
// A concurrent web-crawler simulation with virtual threads and a ConcurrentHashMap
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Phaser;

public class Example3 {
    static final Map<String, List<String>> site = Map.of(
        "/", List.of("/courses", "/about", "/blog"),
        "/courses", List.of("/courses/java", "/courses/python", "/"),
        "/courses/java", List.of("/courses/java/streams", "/courses/java/threads"),
        "/courses/python", List.of("/courses"),
        "/blog", List.of("/blog/post-1", "/blog/post-2"),
        "/blog/post-1", List.of("/courses/java"));

    public static void main(String[] args) {
        Set<String> visited = ConcurrentHashMap.newKeySet();
        Phaser pending = new Phaser(1);                      // counts tasks still running
        try (ExecutorService ex = Executors.newVirtualThreadPerTaskExecutor()) {
            crawl("/", visited, pending, ex);
            pending.arriveAndAwaitAdvance();                 // wait until every crawl task has finished
        }
        System.out.println("visited " + visited.size() + " pages:");
        visited.stream().sorted().forEach(p -> System.out.println("  " + p));
    }

    static void crawl(String page, Set<String> visited, Phaser pending, ExecutorService ex) {
        if (!visited.add(page)) return;                      // atomic "check and add"
        pending.register();
        ex.submit(() -> {
            try {
                Thread.sleep(30);                            // pretend to download the page
                for (String link : site.getOrDefault(page, List.of())) crawl(link, visited, pending, ex);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                pending.arriveAndDeregister();
            }
        });
    }
}
