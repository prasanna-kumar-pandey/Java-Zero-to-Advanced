// Day 090 · Reading and Writing Text Files
// Files.lines with streams, PrintWriter and Scanner on a file
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;
import java.util.stream.Stream;

public class Example3 {
    public static void main(String[] args) throws IOException {
        Path data = Path.of("voltages.txt");
        try (PrintWriter pw = new PrintWriter(Files.newBufferedWriter(data))) {
            java.util.Random r = new java.util.Random(3);
            for (int i = 0; i < 1000; i++) pw.printf("%.1f%n", 230 + r.nextGaussian() * 6);
        }

        try (Stream<String> lines = Files.lines(data)) {
            long over = lines.mapToDouble(Double::parseDouble).filter(v -> v > 240).count();
            System.out.println("readings above 240 V: " + over + " of 1000");
        }
        try (Stream<String> lines = Files.lines(data)) {
            System.out.printf("average %.2f V%n", lines.mapToDouble(Double::parseDouble).average().orElse(0));
        }

        double max = 0;
        try (Scanner sc = new Scanner(data)) {
            while (sc.hasNextDouble()) max = Math.max(max, sc.nextDouble());
        }
        System.out.println("max with Scanner: " + max + " V");
        Files.delete(data);
    }
}
