# Day 093 · CSV Processing and a Mini Report Generator

_File Handling and I/O_

## CSV = comma separated values
The most common data exchange format (Excel, databases, sensors). Reading CSV well means:
- skipping the **header**
- handling **quoted fields** with commas inside: `"Pandey, Prasanna",EE,9.1`
- trimming spaces, ignoring blank lines
- converting types and **reporting bad rows** instead of crashing

For serious work use a library (OpenCSV, Apache Commons CSV); here we write a small parser to understand the problem.

## Writing CSV
Quote fields that contain commas or quotes; double any quotes inside (`"He said ""hi"""`).

## Random access files
`RandomAccessFile(name, "rw")` can `seek(position)` and read/write anywhere — useful for fixed-size records (a simple database).

## Examples

### Example 1: Parsing CSV with quoted fields and bad rows  ([`Example1.java`](Example1.java))

```java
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
```

### Example 2: CSV in, summary CSV out: a sales report  ([`Example2.java`](Example2.java))

```java
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

record Sale(String month, String region, String product, int units, double price) {
    double revenue() { return units * price; }
    static Sale parse(String line) {
        String[] p = line.split(",");
        return new Sale(p[0], p[1], p[2], Integer.parseInt(p[3]), Double.parseDouble(p[4]));
    }
}

public class Example2 {
    public static void main(String[] args) throws IOException {
        Path in = Path.of("sales.csv"), out = Path.of("summary.csv");
        StringBuilder sb = new StringBuilder("month,region,product,units,price\n");
        String[] regions = {"North", "South", "West"}, products = {"Inverter", "Panel", "Battery"};
        double[] prices = {42_000, 13_500, 61_000};
        int k = 0;
        for (String m : new String[] {"2026-09", "2026-10", "2026-11"})
            for (String r : regions)
                for (int p = 0; p < 3; p++) sb.append(String.format("%s,%s,%s,%d,%.0f%n", m, r, products[p], 2 + (k++ * 7) % 9, prices[p]));
        Files.writeString(in, sb);

        List<Sale> sales;
        try (var lines = Files.lines(in)) { sales = lines.skip(1).map(Sale::parse).toList(); }
        Map<String, Double> byRegion = sales.stream().collect(Collectors.groupingBy(Sale::region, TreeMap::new, Collectors.summingDouble(Sale::revenue)));
        Map<String, Integer> unitsByProduct = sales.stream().collect(Collectors.groupingBy(Sale::product, TreeMap::new, Collectors.summingInt(Sale::units)));

        try (PrintWriter pw = new PrintWriter(Files.newBufferedWriter(out))) {
            pw.println("region,revenue");
            byRegion.forEach((r, rev) -> pw.printf("%s,%.2f%n", r, rev));
        }
        System.out.println(sales.size() + " sales rows read");
        System.out.print("summary.csv:\n" + Files.readString(out));
        System.out.println("units by product: " + unitsByProduct);
        Files.delete(in);
        Files.delete(out);
    }
}
```

### Example 3: RandomAccessFile: fixed-size records you can update in place  ([`Example3.java`](Example3.java))

```java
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
```

## Practice

1. Read a CSV of products and write a new CSV containing only items below reorder level.
2. Add support for a different separator (`;`) to the parser.
3. Export a `List<Student>` to CSV with proper quoting.
4. Build a phone-book with RandomAccessFile that can search by record number.

---

[⬅ Day 092](../Day-092-Serialization-Saving-Objects/README.md) · [🏠 Home](../README.md) · [Day 094 ➡](../Day-094-Threads-Creating-Starting-and-Joining/README.md)
