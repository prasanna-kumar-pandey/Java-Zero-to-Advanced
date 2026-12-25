// Day 113 · Logging, Debugging and Writing Clean Java
// java.util.logging with levels, a custom format and a log file
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.logging.FileHandler;
import java.util.logging.Formatter;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
import java.util.logging.StreamHandler;

public class Example1 {
    private static final Logger LOG = Logger.getLogger("microgrid.controller");

    static class OneLine extends Formatter {
        @Override public String format(LogRecord r) { return String.format("%-7s %s%n", r.getLevel(), formatMessage(r)); }
    }

    public static void main(String[] args) throws IOException {
        LOG.setUseParentHandlers(false);                       // don't also print with the default console format
        StreamHandler console = new StreamHandler(System.out, new OneLine());
        console.setLevel(Level.ALL);
        LOG.addHandler(console);
        FileHandler file = new FileHandler("controller.log");   // the same messages also go to a file
        file.setFormatter(new OneLine());
        LOG.addHandler(file);

        LOG.setLevel(Level.INFO);
        LOG.info("controller started");
        LOG.fine("this FINE message is hidden at level INFO");
        LOG.warning("battery at 18%");
        LOG.log(Level.SEVERE, "inverter fault code {0} on unit {1}", new Object[] {"E-42", 3});
        LOG.setLevel(Level.FINE);
        LOG.fine("now FINE messages appear too");
        console.flush();
        file.close();
        System.out.println("log file has " + Files.readAllLines(Path.of("controller.log")).size() + " lines");
        Files.delete(Path.of("controller.log"));
    }
}
