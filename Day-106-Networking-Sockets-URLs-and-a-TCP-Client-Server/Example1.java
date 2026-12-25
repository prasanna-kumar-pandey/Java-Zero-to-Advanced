// Day 106 · Networking: Sockets, URLs and a TCP Client-Server
// A TCP echo server and client on localhost
// Run: java Example1.java        (or: javac Example1.java && java Example1)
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
