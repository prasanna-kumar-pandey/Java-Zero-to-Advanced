// Day 093 · CSV Processing and a Mini Report Generator
// CSV in, summary CSV out: a sales report
// Run: java Example2.java        (or: javac Example2.java && java Example2)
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
