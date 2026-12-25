// Day 059 · Immutability, Composition and Object Relationships
// Writing an immutable class correctly
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.ArrayList;
import java.util.List;

final class Route {
    private final String name;
    private final List<String> stops;

    Route(String name, List<String> stops) {
        this.name = name;
        this.stops = new ArrayList<>(stops);            // defensive copy IN
    }

    String name() { return name; }
    List<String> stops() { return List.copyOf(stops); }   // unmodifiable copy OUT

    Route withStop(String stop) {                         // "modification" returns a new object
        List<String> more = new ArrayList<>(stops);
        more.add(stop);
        return new Route(name, more);
    }

    @Override public String toString() { return name + " " + stops; }
}

public class Example1 {
    public static void main(String[] args) {
        List<String> input = new ArrayList<>(List.of("Kurukshetra", "Pipli", "Shahabad"));
        Route r1 = new Route("Bus 22", input);
        input.add("HACKED");                                // does not affect r1
        try { r1.stops().add("HACKED"); } catch (UnsupportedOperationException e) { System.out.println("stops() is read-only"); }
        Route r2 = r1.withStop("Ambala");
        System.out.println("r1 = " + r1);
        System.out.println("r2 = " + r2);
    }
}
