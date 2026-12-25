# Day 091 · Byte Streams, Buffered and Data Streams

_File Handling and I/O_

## Two families of streams
| | Bytes (binary) | Characters (text) |
|--|----------------|-------------------|
| base classes | `InputStream` / `OutputStream` | `Reader` / `Writer` |
| files | `FileInputStream`, `FileOutputStream` | `FileReader`, `FileWriter` |
| buffering | `BufferedInputStream`, `BufferedOutputStream` | `BufferedReader`, `BufferedWriter` |
| primitives | `DataInputStream`, `DataOutputStream` | |
| objects | `ObjectInputStream`, `ObjectOutputStream` | |
| memory | `ByteArrayInputStream`, `ByteArrayOutputStream` | `StringReader`, `StringWriter` |
| bridge | `InputStreamReader`, `OutputStreamWriter` (bytes ↔ chars with an encoding) | |

These are **decorators**: wrap one stream in another to add features: `new DataOutputStream(new BufferedOutputStream(new FileOutputStream(f)))`.

## Why buffer?
Every `read()` on an unbuffered stream can be a system call. A buffer (8 KB by default) makes many small reads/writes fast.

## Binary data
`DataOutputStream.writeInt/writeDouble/writeUTF` write fixed binary formats; read them back in **the same order** with `DataInputStream`. `EOFException` marks the end.

## Examples

### Example 1: Copying bytes and the effect of buffering  ([`Example1.java`](Example1.java))

```java
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class Example1 {
    static long copy(InputStream in, OutputStream out) throws IOException {
        long n = 0;
        int b;
        while ((b = in.read()) != -1) { out.write(b); n++; }           // one byte at a time
        return n;
    }

    public static void main(String[] args) throws IOException {
        byte[] data = new byte[300_000];
        new java.util.Random(1).nextBytes(data);
        Files.write(Path.of("blob.bin"), data);

        long t0 = System.nanoTime();
        try (InputStream in = new FileInputStream("blob.bin"); OutputStream out = new FileOutputStream("copy1.bin")) { copy(in, out); }
        long t1 = System.nanoTime();
        try (InputStream in = new BufferedInputStream(new FileInputStream("blob.bin"));
             OutputStream out = new BufferedOutputStream(new FileOutputStream("copy2.bin"))) { copy(in, out); }
        long t2 = System.nanoTime();
        try (InputStream in = new FileInputStream("blob.bin"); OutputStream out = new FileOutputStream("copy3.bin")) { in.transferTo(out); }

        boolean same = java.util.Arrays.equals(data, Files.readAllBytes(Path.of("copy2.bin"))) && Files.mismatch(Path.of("copy1.bin"), Path.of("copy3.bin")) == -1;
        System.out.println("copies identical: " + same + ", buffered copy faster: " + ((t2 - t1) < (t1 - t0)));
        for (String f : new String[] {"blob.bin", "copy1.bin", "copy2.bin", "copy3.bin"}) Files.delete(Path.of(f));
    }
}
```

### Example 2: DataOutputStream and DataInputStream: a binary meter log  ([`Example2.java`](Example2.java))

```java
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Example2 {
    public static void main(String[] args) throws IOException {
        String file = "meter.dat";
        try (DataOutputStream out = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file)))) {
            String[] ids = {"EM-101", "EM-102", "EM-103"};
            for (int i = 0; i < ids.length; i++) {
                out.writeUTF(ids[i]);                 // string
                out.writeLong(1_764_140_400L + i * 900);   // timestamp
                out.writeDouble(230.5 - i * 1.2);     // voltage
                out.writeInt(1520 + i * 37);          // energy
                out.writeBoolean(i != 1);             // healthy?
            }
        }
        System.out.println("file size: " + Files.size(Path.of(file)) + " bytes (binary, not readable as text)");

        try (DataInputStream in = new DataInputStream(new BufferedInputStream(new FileInputStream(file)))) {
            while (true) {
                String id = in.readUTF();            // same order as written
                long ts = in.readLong();
                double v = in.readDouble();
                int kwh = in.readInt();
                boolean ok = in.readBoolean();
                System.out.printf("%s t=%d %.1f V %d kWh %s%n", id, ts, v, kwh, ok ? "OK" : "FAULT");
            }
        } catch (EOFException end) {
            System.out.println("end of file reached");
        }
        Files.delete(Path.of(file));
    }
}
```

### Example 3: In-memory streams and the byte/char bridge with an encoding  ([`Example3.java`](Example3.java))

```java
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
```

## Practice

1. Copy an image file using a byte array buffer of 4 KB.
2. Store 100 student records (roll, marks) in a binary file and read back the topper.
3. Compare the size of the same 1000 doubles stored as text and as binary.
4. What happens if you read the fields in a different order than they were written?

---

[⬅ Day 090](../Day-090-Reading-and-Writing-Text-Files/README.md) · [🏠 Home](../README.md) · [Day 092 ➡](../Day-092-Serialization-Saving-Objects/README.md)
