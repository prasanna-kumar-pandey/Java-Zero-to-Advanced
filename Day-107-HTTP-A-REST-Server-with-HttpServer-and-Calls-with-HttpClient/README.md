# Day 107 · HTTP: A REST Server with HttpServer and Calls with HttpClient

_Advanced Java_

## HTTP in one minute
A **request** has a method (`GET`, `POST`, `PUT`, `DELETE`), a path, headers and an optional body. A **response** has a status code (200 OK, 201 Created, 400 Bad Request, 404 Not Found, 500 Server Error), headers and a body (often **JSON**).

## Server: com.sun.net.httpserver (built into the JDK)
```java
HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
server.createContext("/hello", exchange -> { ... exchange.sendResponseHeaders(200, bytes.length); ... });
server.setExecutor(Executors.newVirtualThreadPerTaskExecutor());
server.start();
```
Real projects use frameworks (**Spring Boot**, Quarkus, Micronaut, Javalin) but the ideas are the same.

## Client: java.net.http.HttpClient (Java 11)
```java
HttpClient client = HttpClient.newHttpClient();
HttpRequest req = HttpRequest.newBuilder(URI.create(url)).header("Accept", "application/json").GET().build();
HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());   // or sendAsync
res.statusCode(); res.body();
```
For JSON parsing use a library (Jackson, Gson); here we build and read small JSON strings by hand.

## Examples

### Example 1: A tiny REST API for meter readings, called with HttpClient  ([`Example1.java`](Example1.java))

```java
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;

public class Example1 {
    static final Map<String, Double> meters = new ConcurrentHashMap<>(Map.of("EM-1", 1520.5, "EM-2", 880.0));

    static void reply(HttpExchange ex, int status, String json) throws IOException {
        byte[] body = json.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", "application/json");
        ex.sendResponseHeaders(status, body.length);
        try (OutputStream os = ex.getResponseBody()) { os.write(body); }
    }

    static void handle(HttpExchange ex) throws IOException {
        String[] parts = ex.getRequestURI().getPath().split("/");           // /meters or /meters/EM-1
        String method = ex.getRequestMethod();
        if (parts.length == 2 && method.equals("GET")) {
            String list = new TreeMap<>(meters).entrySet().stream().map(e -> "{\"id\":\"" + e.getKey() + "\",\"kwh\":" + e.getValue() + "}").collect(Collectors.joining(",", "[", "]"));
            reply(ex, 200, list);
        } else if (parts.length == 3 && method.equals("GET")) {
            Double v = meters.get(parts[2]);
            if (v == null) reply(ex, 404, "{\"error\":\"meter " + parts[2] + " not found\"}");
            else reply(ex, 200, "{\"id\":\"" + parts[2] + "\",\"kwh\":" + v + "}");
        } else if (parts.length == 3 && method.equals("PUT")) {
            String body = new String(ex.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            try {
                meters.put(parts[2], Double.parseDouble(body.trim()));
                reply(ex, 201, "{\"saved\":\"" + parts[2] + "\"}");
            } catch (NumberFormatException e) {
                reply(ex, 400, "{\"error\":\"body must be a number\"}");
            }
        } else {
            reply(ex, 405, "{\"error\":\"method not allowed\"}");
        }
    }

    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/meters", Example1::handle);
        server.setExecutor(Executors.newVirtualThreadPerTaskExecutor());
        server.start();
        String base = "http://127.0.0.1:" + server.getAddress().getPort() + "/meters";

        HttpClient client = HttpClient.newHttpClient();
        String[][] calls = {{"GET", ""}, {"GET", "/EM-2"}, {"GET", "/EM-9"}, {"PUT", "/EM-3", "412.75"}, {"PUT", "/EM-4", "lots"}, {"DELETE", "/EM-1"}, {"GET", ""}};
        for (String[] c : calls) {
            HttpRequest.BodyPublisher body = c.length > 2 ? HttpRequest.BodyPublishers.ofString(c[2]) : HttpRequest.BodyPublishers.noBody();
            HttpRequest req = HttpRequest.newBuilder(URI.create(base + c[1])).method(c[0], body).build();
            HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
            System.out.printf("%-6s %-14s -> %d %s%n", c[0], "/meters" + c[1], res.statusCode(), res.body());
        }
        server.stop(0);
    }
}
```

### Example 2: Asynchronous HTTP calls with sendAsync  ([`Example2.java`](Example2.java))

```java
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
```

### Example 3: Building and reading simple JSON by hand (and why libraries exist)  ([`Example3.java`](Example3.java))

```java
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Example3 {
    record Device(String id, String type, double ratedKw, boolean online) {
        String toJson() {
            return String.format("{\"id\":\"%s\",\"type\":\"%s\",\"ratedKw\":%s,\"online\":%b}", id, type, ratedKw, online);
        }
    }

    static Map<String, String> parseFlat(String json) {               // only for flat, simple objects!
        Map<String, String> m = new LinkedHashMap<>();
        Matcher mt = Pattern.compile("\"(\\w+)\"\\s*:\\s*(\"[^\"]*\"|[^,}]+)").matcher(json);
        while (mt.find()) m.put(mt.group(1), mt.group(2).replace("\"", "").trim());
        return m;
    }

    public static void main(String[] args) {
        List<Device> devices = List.of(new Device("INV-1", "inverter", 5.0, true), new Device("BAT-1", "battery", 10.0, false));
        String json = devices.stream().map(Device::toJson).reduce((a, b) -> a + "," + b).map(s -> "[" + s + "]").orElse("[]");
        System.out.println("serialised: " + json);

        String incoming = "{ \"id\": \"PV-9\", \"type\": \"solar\", \"ratedKw\": 7.2, \"online\": true }";
        Map<String, String> f = parseFlat(incoming);
        Device d = new Device(f.get("id"), f.get("type"), Double.parseDouble(f.get("ratedKw")), Boolean.parseBoolean(f.get("online")));
        System.out.println("parsed: " + d);
        System.out.println("Real projects: Jackson -> new ObjectMapper().readValue(json, Device.class)");
    }
}
```

## Practice

1. Add a `DELETE /meters/{id}` endpoint to the REST example.
2. Add a `/health` endpoint that returns `{"status":"UP"}`.
3. Call five URLs of your local server concurrently and print the fastest response.
4. What do the status codes 201, 204, 401 and 503 mean?

---

[⬅ Day 106](../Day-106-Networking-Sockets-URLs-and-a-TCP-Client-Server/README.md) · [🏠 Home](../README.md) · [Day 108 ➡](../Day-108-JDBC-Connecting-Java-to-a-Database/README.md)
