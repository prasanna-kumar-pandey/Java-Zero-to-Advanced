# Day 090 · Reading and Writing Text Files

_File Handling and I/O_

## Small files: one call
```java
String all = Files.readString(path);
List<String> lines = Files.readAllLines(path);
Files.writeString(path, text);                                   // create or overwrite
Files.writeString(path, more, StandardOpenOption.APPEND, StandardOpenOption.CREATE);
Files.write(path, listOfLines);
```

## Large files: streaming, line by line
```java
try (BufferedReader r = Files.newBufferedReader(path)) {
    String line;
    while ((line = r.readLine()) != null) { ... }
}
try (Stream<String> lines = Files.lines(path)) { lines.filter(...).count(); }
try (BufferedWriter w = Files.newBufferedWriter(path)) { w.write("..."); w.newLine(); }
try (PrintWriter pw = new PrintWriter(Files.newBufferedWriter(path))) { pw.printf(...); }
```

## Character encoding
Text files are bytes + an encoding. The NIO methods use **UTF-8** by default; be explicit when needed: `Files.readString(p, StandardCharsets.ISO_8859_1)`. Java 18+ made UTF-8 the default everywhere.

## Classic java.io readers/writers
`FileReader`, `FileWriter(name, append)`, `BufferedReader`, `BufferedWriter`, `InputStreamReader`, `PrintWriter`, `Scanner(File)`.

## Examples

### Example 1: Writing, appending and reading back a log file  ([`Example1.java`](Example1.java))

```java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class Example1 {
    public static void main(String[] args) throws IOException {
        Path log = Path.of("events.log");
        Files.writeString(log, "2026-11-26 09:00 controller started\n");
        Files.writeString(log, "2026-11-26 09:05 battery at 82%\n", StandardOpenOption.APPEND);
        Files.write(log, List.of("2026-11-26 11:30 grid outage, switching to island mode", "2026-11-26 11:45 grid restored"), StandardOpenOption.APPEND);

        List<String> lines = Files.readAllLines(log);
        System.out.println(lines.size() + " lines:");
        for (int i = 0; i < lines.size(); i++) System.out.printf("%2d | %s%n", i + 1, lines.get(i));
        System.out.println("contains 'outage'? " + Files.readString(log).contains("outage"));
        Files.delete(log);
    }
}
```

### Example 2: BufferedReader and BufferedWriter for line-by-line processing  ([`Example2.java`](Example2.java))

```java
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
```

### Example 3: Files.lines with streams, PrintWriter and Scanner on a file  ([`Example3.java`](Example3.java))

```java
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
```

## Practice

1. Count lines, words and characters of a text file (like `wc`).
2. Find and print all lines containing a word, with line numbers (like `grep -n`).
3. Merge two sorted files of numbers into one sorted file.
4. Append a timestamped entry to a diary file every time the program runs.

---

[⬅ Day 089](../Day-089-Paths-Files-and-Directories-java-nio-file/README.md) · [🏠 Home](../README.md) · [Day 091 ➡](../Day-091-Byte-Streams-Buffered-and-Data-Streams/README.md)
