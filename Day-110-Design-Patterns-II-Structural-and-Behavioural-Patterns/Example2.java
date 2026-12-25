// Day 110 · Design Patterns II: Structural and Behavioural Patterns
// Observer and Strategy
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.DoubleUnaryOperator;

class FrequencyMonitor {                                        // OBSERVER: subject
    private final List<Consumer<Double>> listeners = new ArrayList<>();
    void subscribe(Consumer<Double> l) { listeners.add(l); }
    void newReading(double hz) { listeners.forEach(l -> l.accept(hz)); }
}

class ChargingStation {                                          // STRATEGY: pricing can be swapped
    private DoubleUnaryOperator pricing;
    ChargingStation(DoubleUnaryOperator p) { pricing = p; }
    void setPricing(DoubleUnaryOperator p) { pricing = p; }
    double charge(double kwh) { return pricing.applyAsDouble(kwh); }
}

public class Example2 {
    public static void main(String[] args) {
        FrequencyMonitor monitor = new FrequencyMonitor();
        List<String> log = new ArrayList<>();
        monitor.subscribe(hz -> log.add(String.format("%.2f", hz)));
        monitor.subscribe(hz -> { if (hz < 49.8) System.out.println("  ALERT: under-frequency " + hz + " Hz -> shed load"); });
        monitor.subscribe(hz -> { if (hz > 50.2) System.out.println("  ALERT: over-frequency " + hz + " Hz -> reduce generation"); });
        for (double hz : new double[] {50.01, 49.72, 50.05, 50.31}) monitor.newReading(hz);
        System.out.println("logger saw " + log);

        DoubleUnaryOperator flat = kwh -> kwh * 18;
        DoubleUnaryOperator peak = kwh -> kwh * 24;
        DoubleUnaryOperator member = kwh -> Math.max(0, kwh - 5) * 15;      // first 5 kWh free
        ChargingStation st = new ChargingStation(flat);
        System.out.println("30 kWh flat   : Rs " + st.charge(30));
        st.setPricing(peak);
        System.out.println("30 kWh peak   : Rs " + st.charge(30));
        st.setPricing(member);
        System.out.println("30 kWh member : Rs " + st.charge(30));
    }
}
