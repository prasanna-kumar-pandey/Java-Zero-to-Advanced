// Day 107 · HTTP: A REST Server with HttpServer and Calls with HttpClient
// A tiny REST API for meter readings, called with HttpClient
// Run: java Example1.java        (or: javac Example1.java && java Example1)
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
