# Day 110 · Design Patterns II: Structural and Behavioural Patterns

_Advanced Java_

## Structural: how objects are composed
| Pattern | Idea | Java examples |
|---------|------|---------------|
| **Adapter** | make an incompatible interface fit | `Arrays.asList`, `InputStreamReader` |
| **Decorator** | add behaviour by wrapping | `BufferedReader(new FileReader())`, `Collections.unmodifiableList` |
| **Facade** | one simple interface over a complex subsystem | `HttpClient` |
| **Proxy** | a stand-in that controls access | dynamic proxies, lazy loading |
| **Composite** | trees where parts and wholes are treated the same | files/folders, UI components |

## Behavioural: how objects interact
| Pattern | Idea | Java examples |
|---------|------|---------------|
| **Strategy** | swap algorithms at run time | `Comparator` |
| **Observer** | notify subscribers of changes | event listeners, `Flow` API |
| **Command** | an action as an object (undo, queues) | `Runnable` |
| **Template Method** | fixed algorithm with variable steps | abstract classes (seen earlier) |
| **Iterator** | walk a collection | `Iterator` |
| **State** | behaviour changes with internal state | vending machines, protocols |
| **Chain of Responsibility** | pass a request along handlers | servlet filters, logging |

## Examples

### Example 1: Adapter, Decorator and Facade  ([`Example1.java`](Example1.java))

```java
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
```

### Example 2: Observer and Strategy  ([`Example2.java`](Example2.java))

```java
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
```

### Example 3: Command with undo, and a State machine  ([`Example3.java`](Example3.java))

```java
import java.util.ArrayDeque;
import java.util.Deque;

interface Command { void execute(); void undo(); String name(); }

class Breaker {
    boolean closed = false;
    int operations = 0;
}

class CloseCommand implements Command {
    private final Breaker b;
    CloseCommand(Breaker b) { this.b = b; }
    public void execute() { b.closed = true; b.operations++; }
    public void undo() { b.closed = false; }
    public String name() { return "CLOSE"; }
}

class OpenCommand implements Command {
    private final Breaker b;
    OpenCommand(Breaker b) { this.b = b; }
    public void execute() { b.closed = false; b.operations++; }
    public void undo() { b.closed = true; }
    public String name() { return "OPEN"; }
}

enum Light {                                                    // STATE: each state knows the next one
    RED { Light next() { return GREEN; } int seconds() { return 40; } },
    GREEN { Light next() { return YELLOW; } int seconds() { return 35; } },
    YELLOW { Light next() { return RED; } int seconds() { return 5; } };
    abstract Light next();
    abstract int seconds();
}

public class Example3 {
    public static void main(String[] args) {
        Breaker cb = new Breaker();
        Deque<Command> history = new ArrayDeque<>();
        for (Command c : new Command[] {new CloseCommand(cb), new OpenCommand(cb), new CloseCommand(cb)}) {
            c.execute();
            history.push(c);
            System.out.println("executed " + c.name() + " -> breaker " + (cb.closed ? "closed" : "open"));
        }
        while (!history.isEmpty()) {
            Command c = history.pop();
            c.undo();
            System.out.println("undo " + c.name() + " -> breaker " + (cb.closed ? "closed" : "open"));
        }

        Light l = Light.RED;
        int t = 0;
        StringBuilder cycle = new StringBuilder();
        for (int i = 0; i < 4; i++) { cycle.append(String.format("t=%3ds %s, ", t, l)); t += l.seconds(); l = l.next(); }
        System.out.println(cycle + "...");
    }
}
```

## Practice

1. Write a `Folder`/`File` Composite that computes the total size of a tree.
2. Implement a Chain of Responsibility for leave approval (team lead → manager → director).
3. Decorate a `TextSource` with `UpperCase` and `TrimSpaces` decorators.
4. Which pattern does `Comparator` represent? Which does `BufferedReader`?

---

[⬅ Day 109](../Day-109-Design-Patterns-I-Creational-Patterns/README.md) · [🏠 Home](../README.md) · [Day 111 ➡](../Day-111-Unit-Testing-Tests-JUnit-5-and-Test-Driven-Development/README.md)
