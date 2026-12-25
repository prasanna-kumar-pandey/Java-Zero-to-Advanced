// Day 109 · Design Patterns I: Creational Patterns
// Builder for an object with many optional parameters
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.ArrayList;
import java.util.List;

final class SolarSystemQuote {
    private final String customer;
    private final double panelKw;
    private final int batteryKwh;
    private final boolean netMetering;
    private final List<String> extras;

    private SolarSystemQuote(Builder b) {
        this.customer = b.customer; this.panelKw = b.panelKw; this.batteryKwh = b.batteryKwh;
        this.netMetering = b.netMetering; this.extras = List.copyOf(b.extras);
    }

    static Builder builder(String customer) { return new Builder(customer); }

    double price() { return panelKw * 55_000 + batteryKwh * 18_000 + (netMetering ? 7_500 : 0) + extras.size() * 4_000; }

    @Override
    public String toString() {
        return String.format("%s: %.1f kW panels, %d kWh battery, net metering %s, extras %s -> Rs %,.0f", customer, panelKw, batteryKwh, netMetering ? "yes" : "no", extras, price());
    }

    static final class Builder {
        private final String customer;                     // required
        private double panelKw = 3;                        // optional with defaults
        private int batteryKwh = 0;
        private boolean netMetering = true;
        private final List<String> extras = new ArrayList<>();

        private Builder(String customer) { this.customer = customer; }
        Builder panels(double kw) { if (kw <= 0) throw new IllegalArgumentException("kW > 0"); panelKw = kw; return this; }
        Builder battery(int kwh) { batteryKwh = kwh; return this; }
        Builder withoutNetMetering() { netMetering = false; return this; }
        Builder extra(String e) { extras.add(e); return this; }
        SolarSystemQuote build() {
            if (batteryKwh > panelKw * 4) throw new IllegalStateException("battery too large for the panels");
            return new SolarSystemQuote(this);
        }
    }
}

public class Example3 {
    public static void main(String[] args) {
        System.out.println(SolarSystemQuote.builder("Home, Sector 7").build());
        System.out.println(SolarSystemQuote.builder("School").panels(10).battery(20).extra("monitoring app").extra("bird net").build());
        System.out.println(SolarSystemQuote.builder("Farm").panels(5).withoutNetMetering().build());
        try { SolarSystemQuote.builder("Shop").panels(2).battery(15).build(); }
        catch (IllegalStateException e) { System.out.println("rejected: " + e.getMessage()); }
    }
}
