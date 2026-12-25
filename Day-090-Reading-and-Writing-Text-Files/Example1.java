// Day 090 · Reading and Writing Text Files
// Writing, appending and reading back a log file
// Run: java Example1.java        (or: javac Example1.java && java Example1)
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
