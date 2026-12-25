// Day 106 · Networking: Sockets, URLs and a TCP Client-Server
// A multi-client server with virtual threads and a simple protocol
// Run: java Example2.java        (or: javac Example2.java && java Example2)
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
