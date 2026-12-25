// Day 106 · Networking: Sockets, URLs and a TCP Client-Server
// URI parsing, URL encoding and a UDP datagram
// Run: java Example3.java        (or: javac Example3.java && java Example3)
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
