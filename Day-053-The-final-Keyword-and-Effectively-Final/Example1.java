// Day 053 · The final Keyword and Effectively Final
// final variables, blank finals and final references
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.ArrayList;
import java.util.List;

class Grid {
    static final double NOMINAL_FREQUENCY = 50.0;     // constant
    final String region;                              // blank final: set in the constructor
    final List<String> substations = new ArrayList<>();

    Grid(String region) { this.region = region; }
}

public class Example1 {
    public static void main(String[] args) {
        Grid g = new Grid("Northern");
        g.substations.add("Panipat 400 kV");            // the list object can change
        g.substations.add("Kurukshetra 220 kV");
        // g.region = "Southern";        error: cannot assign a value to final variable region
        // g.substations = new ArrayList<>();   error: the reference is final
        System.out.println(g.region + " grid at " + Grid.NOMINAL_FREQUENCY + " Hz: " + g.substations);

        final int limit = 3;
        // limit = 4;   error
        List<String> fixed = List.of("a", "b");        // truly unmodifiable list
        try { fixed.add("c"); } catch (UnsupportedOperationException e) { System.out.println("List.of is unmodifiable; limit = " + limit); }
    }
}
