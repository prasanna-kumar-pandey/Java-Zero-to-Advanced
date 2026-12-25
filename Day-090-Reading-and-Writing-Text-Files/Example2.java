// Day 090 · Reading and Writing Text Files
// BufferedReader and BufferedWriter for line-by-line processing
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Example2 {
    public static void main(String[] args) throws IOException {
        Path in = Path.of("marks.txt"), out = Path.of("result.txt");
        Files.writeString(in, """
                Aakash 78 82 91
                Bindu 45 38 51
                # comment line
                Chetna 92 88 95

                Deepak 33 41 29
                """);

        int students = 0;
        try (BufferedReader r = Files.newBufferedReader(in);
             BufferedWriter w = Files.newBufferedWriter(out)) {
            String line;
            while ((line = r.readLine()) != null) {
                line = line.strip();
                if (line.isEmpty() || line.startsWith("#")) continue;
                String[] p = line.split("\\s+");
                int total = 0;
                for (int i = 1; i < p.length; i++) total += Integer.parseInt(p[i]);
                double avg = total / (double) (p.length - 1);
                w.write(String.format("%-8s %3d %6.2f %s", p[0], total, avg, avg >= 40 ? "PASS" : "FAIL"));
                w.newLine();
                students++;
            }
        }
        System.out.println("processed " + students + " students:");
        System.out.print(Files.readString(out));
        Files.delete(in);
        Files.delete(out);
    }
}
