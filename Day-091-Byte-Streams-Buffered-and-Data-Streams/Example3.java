// Day 091 · Byte Streams, Buffered and Data Streams
// In-memory streams and the byte/char bridge with an encoding
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;

public class Example3 {
    public static void main(String[] args) throws IOException {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (Writer w = new OutputStreamWriter(buffer, StandardCharsets.UTF_8)) {
            w.write("line one\nदूसरी पंक्ति (Hindi)\nline three\n");
        }
        byte[] bytes = buffer.toByteArray();
        System.out.println("bytes written: " + bytes.length);
        System.out.print("hex of first 8 bytes:");
        for (int i = 0; i < 8; i++) System.out.printf(" %02x", bytes[i]);
        System.out.println();

        try (BufferedReader r = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bytes), StandardCharsets.UTF_8))) {
            r.lines().forEach(l -> System.out.println("read: " + l + " (" + l.length() + " chars)"));
        }
        String wrong = new String(bytes, StandardCharsets.ISO_8859_1);
        System.out.println("decoding with the wrong charset gives garbage: " + !wrong.contains("दूसरी"));
    }
}
