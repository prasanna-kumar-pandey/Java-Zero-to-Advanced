// Day 093 · CSV Processing and a Mini Report Generator
// Parsing CSV with quoted fields and bad rows
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Example1 {
    static List<String> parseLine(String line) {
        List<String> out = new ArrayList<>();
        StringBuilder cur = new StringBuilder();
        boolean quoted = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (quoted) {
                if (c == '"' && i + 1 < line.length() && line.charAt(i + 1) == '"') { cur.append('"'); i++; }
                else if (c == '"') quoted = false;
                else cur.append(c);
            } else if (c == '"') quoted = true;
            else if (c == ',') { out.add(cur.toString().trim()); cur.setLength(0); }
            else cur.append(c);
        }
        out.add(cur.toString().trim());
        return out;
    }

    public static void main(String[] args) throws IOException {
        Path csv = Path.of("students.csv");
        Files.writeString(csv, """
                name,branch,cgpa,city
                "Pandey, Prasanna",EE,9.1,Satna
                Ritika,CS,8.4,"Ambala, Haryana"
                Sumit,ME,not-a-number,Delhi

                "Tara ""TJ"" Joshi",EE,8.9,Pune
                """);
        List<String> lines = Files.readAllLines(csv);
        List<String> header = parseLine(lines.get(0));
        int ok = 0;
        for (int i = 1; i < lines.size(); i++) {
            if (lines.get(i).isBlank()) continue;
            List<String> f = parseLine(lines.get(i));
            try {
                double cgpa = Double.parseDouble(f.get(header.indexOf("cgpa")));
                System.out.printf("%-20s %-3s %.1f  %s%n", f.get(0), f.get(1), cgpa, f.get(3));
                ok++;
            } catch (NumberFormatException e) {
                System.out.println("line " + (i + 1) + " skipped: bad cgpa '" + f.get(2) + "'");
            }
        }
        System.out.println(ok + " valid rows");
        Files.delete(csv);
    }
}
