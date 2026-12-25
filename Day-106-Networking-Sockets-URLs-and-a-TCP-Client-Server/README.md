# Day 106 · Networking: Sockets, URLs and a TCP Client-Server

_Advanced Java_

## Networking basics
- **IP address + port** identify a program on a machine (`127.0.0.1` / `localhost` = this machine).
- **TCP** (`Socket`, `ServerSocket`): connection-based, reliable, ordered streams — web, email, databases.
- **UDP** (`DatagramSocket`): connectionless packets, fast, may be lost — video calls, DNS, sensor broadcasts.

## TCP in Java
```java
try (ServerSocket server = new ServerSocket(5000)) {          // server
    Socket client = server.accept();                          // waits for a connection
    BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
    PrintWriter out = new PrintWriter(client.getOutputStream(), true);
}
try (Socket s = new Socket("localhost", 5000)) { ... }        // client
```
A real server handles each client in its own (virtual) thread.

## URI and URL
`URI.create("https://host:8080/path?q=1#top")` → `getScheme()`, `getHost()`, `getPort()`, `getPath()`, `getQuery()`. Encode query values with `URLEncoder.encode(s, UTF_8)`.

## Examples

### Example 1: A TCP echo server and client on localhost  ([`Example1.java`](Example1.java))

```java
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Example1 {
    public static void main(String[] args) throws Exception {
        try (ServerSocket server = new ServerSocket(0)) {               // port 0 = any free port
            int port = server.getLocalPort();
            Thread serverThread = new Thread(() -> {
                try (Socket client = server.accept();
                     BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
                     PrintWriter out = new PrintWriter(client.getOutputStream(), true)) {
                    String line;
                    while ((line = in.readLine()) != null) {
                        if (line.equals("BYE")) { out.println("goodbye"); break; }
                        out.println("echo: " + line.toUpperCase());
                    }
                } catch (IOException e) {
                    System.out.println("server error: " + e.getMessage());
                }
            });
            serverThread.start();

            try (Socket s = new Socket("localhost", port);
                 PrintWriter out = new PrintWriter(s.getOutputStream(), true);
                 BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()))) {
                for (String msg : new String[] {"hello server", "voltage=231", "BYE"}) {
                    out.println(msg);
                    System.out.println("client sent '" + msg + "', got '" + in.readLine() + "'");
                }
            }
            serverThread.join();
            System.out.println("connection closed");
        }
    }
}
```

### Example 2: A multi-client server with virtual threads and a simple protocol  ([`Example2.java`](Example2.java))

```java
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Example2 {
    static final Map<String, Double> readings = new ConcurrentHashMap<>();

    static void handle(Socket client) {
        try (client;
             BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
             PrintWriter out = new PrintWriter(client.getOutputStream(), true)) {
            String[] cmd = in.readLine().split(" ");
            switch (cmd[0]) {
                case "PUT" -> { readings.merge(cmd[1], Double.parseDouble(cmd[2]), Double::sum); out.println("OK"); }
                case "GET" -> out.println(readings.getOrDefault(cmd[1], 0.0));
                default -> out.println("ERR unknown command");
            }
        } catch (IOException | RuntimeException e) {
            System.out.println("client error: " + e.getMessage());
        }
    }

    static String send(int port, String message) throws IOException {
        try (Socket s = new Socket("localhost", port);
             PrintWriter out = new PrintWriter(s.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()))) {
            out.println(message);
            return in.readLine();
        }
    }

    public static void main(String[] args) throws Exception {
        ServerSocket server = new ServerSocket(0);
        int port = server.getLocalPort();
        ExecutorService ex = Executors.newVirtualThreadPerTaskExecutor();
        Thread acceptor = new Thread(() -> {
            try { while (true) { Socket c = server.accept(); ex.submit(() -> handle(c)); } }
            catch (IOException closed) { /* server socket closed: stop accepting */ }
        });
        acceptor.start();

        try (ExecutorService clients = Executors.newVirtualThreadPerTaskExecutor()) {        // 50 meters report at once
            for (int i = 0; i < 50; i++) {
                final int m = i;
                clients.submit(() -> send(port, "PUT feeder-" + (m % 2) + " " + (m + 1)));
            }
        }
        System.out.println("feeder-0 total = " + send(port, "GET feeder-0") + ", feeder-1 total = " + send(port, "GET feeder-1"));
        System.out.println("bad command -> " + send(port, "DELETE x"));
        server.close();
        acceptor.join();
        ex.close();
    }
}
```

### Example 3: URI parsing, URL encoding and a UDP datagram  ([`Example3.java`](Example3.java))

```java
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.URI;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class Example3 {
    public static void main(String[] args) throws Exception {
        URI u = URI.create("https://api.example.com:8443/v1/meters/EM-7/readings?from=2026-11-01&limit=50#latest");
        System.out.println("scheme " + u.getScheme() + ", host " + u.getHost() + ", port " + u.getPort());
        System.out.println("path " + u.getPath() + ", query " + u.getQuery() + ", fragment " + u.getFragment());
        System.out.println("resolve ../tariffs -> " + u.resolve("../tariffs"));

        String q = "city=Kurukshetra & name=Prasanna Pandey";
        String encoded = URLEncoder.encode(q, StandardCharsets.UTF_8);
        System.out.println("encoded: " + encoded + "\ndecoded: " + URLDecoder.decode(encoded, StandardCharsets.UTF_8));

        try (DatagramSocket receiver = new DatagramSocket(0, InetAddress.getLoopbackAddress());
             DatagramSocket sender = new DatagramSocket()) {
            byte[] msg = "TEMP=41.5C".getBytes(StandardCharsets.UTF_8);
            sender.send(new DatagramPacket(msg, msg.length, InetAddress.getLoopbackAddress(), receiver.getLocalPort()));
            DatagramPacket packet = new DatagramPacket(new byte[512], 512);
            receiver.setSoTimeout(2000);
            receiver.receive(packet);
            System.out.println("UDP received: " + new String(packet.getData(), 0, packet.getLength(), StandardCharsets.UTF_8));
        }
        System.out.println("localhost is " + InetAddress.getLoopbackAddress().getHostAddress());
    }
}
```

## Practice

1. Build a TCP "time server" that sends the current time to every client that connects.
2. Turn the echo server into a calculator server ("ADD 4 5" → 9).
3. Parse a list of URLs and group them by host.
4. When would you choose UDP over TCP?

---

[⬅ Day 105](../Day-105-The-Java-Platform-Module-System-JPMS/README.md) · [🏠 Home](../README.md) · [Day 107 ➡](../Day-107-HTTP-A-REST-Server-with-HttpServer-and-Calls-with-HttpClient/README.md)
