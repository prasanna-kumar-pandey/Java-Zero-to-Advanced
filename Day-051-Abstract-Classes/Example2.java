// Day 051 · Abstract Classes
// The template method pattern
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.ArrayList;
import java.util.List;

abstract class DataImporter {
    final void run(String source) {                         // the fixed algorithm
        List<String> raw = read(source);
        List<double[]> rows = new ArrayList<>();
        for (String line : raw) {
            if (isValid(line)) rows.add(parse(line));
            else System.out.println("  skipped bad line: " + line);
        }
        report(rows);
    }

    protected abstract List<String> read(String source);
    protected abstract double[] parse(String line);

    protected boolean isValid(String line) { return !line.isBlank(); }        // hook with a default

    protected void report(List<double[]> rows) {
        double sum = 0;
        for (double[] r : rows) sum += r[r.length - 1];
        System.out.printf("  %s: %d rows, total %.1f%n", getClass().getSimpleName(), rows.size(), sum);
    }
}

class CsvImporter extends DataImporter {
    protected List<String> read(String source) { return List.of(source.split("\n")); }
    protected double[] parse(String line) {
        String[] p = line.split(",");
        return new double[] {Double.parseDouble(p[0]), Double.parseDouble(p[1])};
    }
    @Override protected boolean isValid(String line) { return line.matches("[\\d.]+,[\\d.]+"); }
}

class FixedWidthImporter extends DataImporter {
    protected List<String> read(String source) { return List.of(source.split("\n")); }
    protected double[] parse(String line) { return new double[] {Double.parseDouble(line.substring(0, 5).trim()), Double.parseDouble(line.substring(5).trim())}; }
}

public class Example2 {
    public static void main(String[] args) {
        new CsvImporter().run("1,230.5\n2,229.8\noops\n3,231.0");
        new FixedWidthImporter().run("   10   12.5\n   20   15.0");
    }
}
