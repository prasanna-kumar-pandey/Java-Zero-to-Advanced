// Day 107 · HTTP: A REST Server with HttpServer and Calls with HttpClient
// Asynchronous HTTP calls with sendAsync
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;

public class Example2 {
    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/price", ex -> {
            String item = ex.getRequestURI().getQuery().split("=")[1];
            try { Thread.sleep(150); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }   // slow backend
            byte[] b = String.valueOf(item.length() * 1000 + 499).getBytes(StandardCharsets.UTF_8);
            ex.sendResponseHeaders(200, b.length);
            try (var os = ex.getResponseBody()) { os.write(b); }
        });
        server.setExecutor(Executors.newVirtualThreadPerTaskExecutor());
        server.start();
        String base = "http://127.0.0.1:" + server.getAddress().getPort() + "/price?item=";

        HttpClient client = HttpClient.newHttpClient();
        List<String> items = List.of("inverter", "battery", "panel", "meter", "cable");
        long t0 = System.nanoTime();
        List<CompletableFuture<String>> futures = items.stream()
            .map(it -> client.sendAsync(HttpRequest.newBuilder(URI.create(base + it)).build(), HttpResponse.BodyHandlers.ofString())
                .thenApply(r -> it + "=" + r.body()))
            .toList();
        List<String> prices = futures.stream().map(CompletableFuture::join).toList();
        long asyncMs = (System.nanoTime() - t0) / 1_000_000;
        System.out.println(prices);

        long t1 = System.nanoTime();
        for (String it : items) client.send(HttpRequest.newBuilder(URI.create(base + it)).build(), HttpResponse.BodyHandlers.ofString());
        long syncMs = (System.nanoTime() - t1) / 1_000_000;
        System.out.println("5 async calls of 150 ms overlapped, faster than 5 blocking calls one after another: " + (asyncMs < syncMs));
        server.stop(0);
    }
}
