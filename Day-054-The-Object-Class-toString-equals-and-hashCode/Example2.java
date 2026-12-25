// Day 054 · The Object Class: toString, equals and hashCode
// What goes wrong when equals is overridden without hashCode
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.HashMap;
import java.util.Map;

@SuppressWarnings("overrides")                 // javac -Xlint warns about exactly this mistake
class BadKey {
    final String meterId;
    BadKey(String id) { meterId = id; }
    @Override public boolean equals(Object o) { return o instanceof BadKey k && k.meterId.equals(meterId); }
    // hashCode() NOT overridden -> equal keys land in different buckets
}

class GoodKey {
    final String meterId;
    GoodKey(String id) { meterId = id; }
    @Override public boolean equals(Object o) { return o instanceof GoodKey k && k.meterId.equals(meterId); }
    @Override public int hashCode() { return meterId.hashCode(); }
}

public class Example2 {
    public static void main(String[] args) {
        Map<BadKey, Double> bad = new HashMap<>();
        bad.put(new BadKey("EM-7"), 1234.5);
        System.out.println("BadKey lookup : " + bad.get(new BadKey("EM-7")) + "  (lost!)");
        bad.put(new BadKey("EM-7"), 99.0);
        System.out.println("BadKey map size: " + bad.size() + " (duplicate keys)");

        Map<GoodKey, Double> good = new HashMap<>();
        good.put(new GoodKey("EM-7"), 1234.5);
        good.put(new GoodKey("EM-7"), 99.0);
        System.out.println("GoodKey lookup : " + good.get(new GoodKey("EM-7")) + ", size " + good.size());
    }
}
