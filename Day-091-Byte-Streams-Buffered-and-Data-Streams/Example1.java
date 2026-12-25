// Day 091 · Byte Streams, Buffered and Data Streams
// Copying bytes and the effect of buffering
// Run: java Example1.java        (or: javac Example1.java && java Example1)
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
