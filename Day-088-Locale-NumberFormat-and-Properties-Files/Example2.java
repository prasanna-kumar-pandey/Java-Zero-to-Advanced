// Day 088 · Locale, NumberFormat and Properties Files
// Reading and writing a Properties configuration
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.Properties;

public class Example2 {
    public static void main(String[] args) throws IOException {
        String file = """
                # micro-grid controller settings
                grid.voltage=230
                grid.frequency=50
                battery.capacity.kwh=120
                mode=island
                """;
        Properties cfg = new Properties();
        cfg.load(new StringReader(file));                      // from a file: Files.newBufferedReader(path)
        double v = Double.parseDouble(cfg.getProperty("grid.voltage"));
        String mode = cfg.getProperty("mode");
        String logLevel = cfg.getProperty("log.level", "INFO");     // default when missing
        System.out.println("voltage " + v + ", mode " + mode + ", log level " + logLevel + ", keys " + cfg.stringPropertyNames().size());

        cfg.setProperty("mode", "grid-connected");
        cfg.setProperty("log.level", "DEBUG");
        StringWriter out = new StringWriter();
        cfg.store(out, "updated settings");
        long lines = out.toString().lines().filter(l -> !l.startsWith("#")).count();
        System.out.println("stored " + lines + " properties; mode is now " + cfg.getProperty("mode"));
    }
}
