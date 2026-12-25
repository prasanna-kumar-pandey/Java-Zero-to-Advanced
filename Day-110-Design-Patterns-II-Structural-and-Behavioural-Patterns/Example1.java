// Day 110 · Design Patterns II: Structural and Behavioural Patterns
// Adapter, Decorator and Facade
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.List;

interface PowerReading { double watts(); }

class LegacyMeter {                                         // old API we can't change: gives volts and amps
    double volts() { return 230; }
    double milliAmps() { return 8_700; }
}

class LegacyMeterAdapter implements PowerReading {           // ADAPTER
    private final LegacyMeter meter;
    LegacyMeterAdapter(LegacyMeter m) { meter = m; }
    public double watts() { return meter.volts() * meter.milliAmps() / 1000; }
}

interface Coffee { double cost(); String describe(); }
class Espresso implements Coffee { public double cost() { return 120; } public String describe() { return "espresso"; } }
abstract class CoffeeDecorator implements Coffee {           // DECORATOR
    protected final Coffee inner;
    CoffeeDecorator(Coffee c) { inner = c; }
}
class Milk extends CoffeeDecorator { Milk(Coffee c) { super(c); } public double cost() { return inner.cost() + 30; } public String describe() { return inner.describe() + " + milk"; } }
class Caramel extends CoffeeDecorator { Caramel(Coffee c) { super(c); } public double cost() { return inner.cost() + 45; } public String describe() { return inner.describe() + " + caramel"; } }

class HomeEnergyFacade {                                     // FACADE over several subsystems
    private final List<PowerReading> sources;
    HomeEnergyFacade(List<PowerReading> s) { sources = s; }
    String dailyReport() {
        double w = sources.stream().mapToDouble(PowerReading::watts).sum();
        return String.format("load %.0f W, energy/day %.1f kWh, cost Rs %.2f", w, w * 24 / 1000, w * 24 / 1000 * 7.5);
    }
}

public class Example1 {
    public static void main(String[] args) {
        PowerReading old = new LegacyMeterAdapter(new LegacyMeter());
        PowerReading modern = () -> 450;
        System.out.println("adapter: legacy meter gives " + old.watts() + " W");
        Coffee order = new Caramel(new Milk(new Milk(new Espresso())));
        System.out.println("decorator: " + order.describe() + " = Rs " + order.cost());
        System.out.println("facade: " + new HomeEnergyFacade(List.of(old, modern)).dailyReport());
    }
}
