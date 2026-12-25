// Day 093 · CSV Processing and a Mini Report Generator
// RandomAccessFile: fixed-size records you can update in place
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.file.Files;
import java.nio.file.Path;

public class Example3 {
    static final int NAME_LEN = 16, RECORD = NAME_LEN * 2 + 8;     // chars + double

    static void write(RandomAccessFile f, int index, String name, double balance) throws IOException {
        f.seek((long) index * RECORD);
        StringBuilder padded = new StringBuilder(name);
        padded.setLength(NAME_LEN);                                    // pad with \0
        f.writeChars(padded.toString());
        f.writeDouble(balance);
    }

    static String read(RandomAccessFile f, int index) throws IOException {
        f.seek((long) index * RECORD);
        StringBuilder name = new StringBuilder();
        for (int i = 0; i < NAME_LEN; i++) { char c = f.readChar(); if (c != 0) name.append(c); }
        return String.format("#%d %-10s %10.2f", index, name, f.readDouble());
    }

    public static void main(String[] args) throws IOException {
        try (RandomAccessFile f = new RandomAccessFile("accounts.db", "rw")) {
            write(f, 0, "Ananya", 15_000);
            write(f, 1, "Bhavesh", 2_750.5);
            write(f, 2, "Chandni", 48_200);
            System.out.println("records: " + f.length() / RECORD);
            write(f, 1, "Bhavesh", 9_999.99);                          // update record 1 only
            for (int i = 2; i >= 0; i--) System.out.println(read(f, i));
        }
        Files.delete(Path.of("accounts.db"));
    }
}
