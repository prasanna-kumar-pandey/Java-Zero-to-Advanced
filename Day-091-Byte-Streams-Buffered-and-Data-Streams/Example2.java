// Day 091 · Byte Streams, Buffered and Data Streams
// DataOutputStream and DataInputStream: a binary meter log
// Run: java Example2.java        (or: javac Example2.java && java Example2)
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
