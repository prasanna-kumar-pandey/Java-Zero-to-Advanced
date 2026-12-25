// Day 046 · static Members, Static and Instance Initializer Blocks
// A utility class with only static methods and a static lookup table
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.HashMap;
import java.util.Map;

final class ElectricalUtils {
    private ElectricalUtils() { }                       // no objects of a utility class

    static final Map<String, Double> RESISTIVITY;       // ohm-metre at 20 C
    static {
        RESISTIVITY = new HashMap<>();
        RESISTIVITY.put("copper", 1.68e-8);
        RESISTIVITY.put("aluminium", 2.65e-8);
        RESISTIVITY.put("silver", 1.59e-8);
    }

    static double resistance(String material, double lengthM, double areaMm2) {
        return RESISTIVITY.get(material) * lengthM / (areaMm2 * 1e-6);
    }

    static double voltageDrop(double currentA, double resistanceOhm) { return currentA * resistanceOhm; }
}

public class Example3 {
    public static void main(String[] args) {
        for (String m : new String[] {"copper", "aluminium"}) {
            double r = ElectricalUtils.resistance(m, 2 * 50, 4);           // 50 m run, go and return
            System.out.printf("%-9s 4 mm2, 50 m: R = %.4f ohm, drop at 20 A = %.2f V%n", m, r, ElectricalUtils.voltageDrop(20, r));
        }
    }
}
