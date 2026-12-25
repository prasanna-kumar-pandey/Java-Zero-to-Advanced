// Day 114 · Modern Java Features Tour (Java 8 to 21) and JShell
// var, enhanced switch, records, text blocks and patterns together
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.ArrayList;
import java.util.Map;

public class Example1 {
    sealed interface Event permits Outage, Restored, Reading { }
    record Outage(String feeder, int minutes) implements Event { }
    record Restored(String feeder) implements Event { }
    record Reading(String meter, double kwh) implements Event { }

    static String describe(Event e) {
        return switch (e) {
            case Outage(var feeder, var min) when min > 60 -> "LONG outage on " + feeder + " (" + min + " min)";
            case Outage o -> "short outage on " + o.feeder();
            case Restored r -> r.feeder() + " restored";
            case Reading(var meter, var kwh) -> meter + " read " + kwh + " kWh";
        };
    }

    public static void main(String[] args) {
        var events = new ArrayList<Event>();                  // var: type inferred
        events.add(new Reading("EM-7", 12.5));
        events.add(new Outage("F-North", 95));
        events.add(new Outage("F-South", 12));
        events.add(new Restored("F-North"));
        for (var e : events) System.out.println(describe(e));

        var summary = """
                Report
                  events : %d
                  feeders: %s
                """.formatted(events.size(), Map.of("F-North", 2, "F-South", 1).keySet().stream().sorted().toList());
        System.out.print(summary);
        Object o = 42;
        if (o instanceof Integer i && i > 40) System.out.println("pattern matching instanceof: " + (i + 1));
    }
}
