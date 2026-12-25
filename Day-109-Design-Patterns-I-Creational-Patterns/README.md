# Day 109 · Design Patterns I: Creational Patterns

_Advanced Java_

## What are design patterns?
Proven, named solutions to recurring design problems (the "Gang of Four" book lists 23). They give a shared vocabulary: "use a Builder here".

## Creational patterns: how objects are created
| Pattern | Idea | Java examples |
|---------|------|---------------|
| **Singleton** | exactly one instance, global access | `Runtime.getRuntime()`; best: an `enum` or a holder class |
| **Factory Method** | a method decides which subclass to create | `List.of`, `Calendar.getInstance`, `NumberFormat.getInstance` |
| **Abstract Factory** | families of related objects | UI toolkits, JDBC drivers |
| **Builder** | step-by-step construction of complex objects | `StringBuilder`, `HttpRequest.newBuilder()`, Lombok `@Builder` |
| **Prototype** | create by copying an existing object | `clone()`, copy constructors |

Singletons are often overused (hidden global state makes testing hard) — prefer dependency injection when possible.

## Examples

### Example 1: Singleton: eager, lazy holder and enum versions  ([`Example1.java`](Example1.java))

```java
public class Example1 {
    static final class AppConfig {                              // lazy, thread-safe holder idiom
        private AppConfig() { System.out.println("  AppConfig created once"); }
        private static class Holder { static final AppConfig INSTANCE = new AppConfig(); }
        static AppConfig get() { return Holder.INSTANCE; }
        String tariffFile() { return "tariffs-2026.csv"; }
    }

    enum IdGenerator {                                          // enum singleton: simplest and safest
        INSTANCE;
        private int next = 1000;
        synchronized String nextId(String prefix) { return prefix + "-" + next++; }
    }

    public static void main(String[] args) {
        System.out.println("before first use");
        AppConfig a = AppConfig.get(), b = AppConfig.get();
        System.out.println("same instance: " + (a == b) + ", file " + a.tariffFile());
        System.out.println(IdGenerator.INSTANCE.nextId("BILL") + ", " + IdGenerator.INSTANCE.nextId("BILL") + ", " + IdGenerator.INSTANCE.nextId("METER"));
        System.out.println("Runtime is a JDK singleton: " + (Runtime.getRuntime() == Runtime.getRuntime()));
    }
}
```

### Example 2: Factory method and abstract factory  ([`Example2.java`](Example2.java))

```java
import java.util.List;

interface Notification { String send(String to, String msg); }
class SmsNotification implements Notification { public String send(String to, String m) { return "SMS to " + to + ": " + m; } }
class EmailNotification implements Notification { public String send(String to, String m) { return "EMAIL to " + to + ": " + m; } }
class WhatsAppNotification implements Notification { public String send(String to, String m) { return "WHATSAPP to " + to + ": " + m; } }

final class NotificationFactory {                              // factory method
    private NotificationFactory() { }
    static Notification create(String channel) {
        return switch (channel.toLowerCase()) {
            case "sms" -> new SmsNotification();
            case "email" -> new EmailNotification();
            case "whatsapp" -> new WhatsAppNotification();
            default -> throw new IllegalArgumentException("unknown channel " + channel);
        };
    }
}

interface Button { String render(); }
interface Chart { String render(); }
interface UiFactory { Button button(String label); Chart chart(String title); }       // abstract factory

class LightTheme implements UiFactory {
    public Button button(String l) { return () -> "[ " + l + " ] (light)"; }
    public Chart chart(String t) { return () -> "chart '" + t + "' on white"; }
}
class DarkTheme implements UiFactory {
    public Button button(String l) { return () -> "[ " + l + " ] (dark)"; }
    public Chart chart(String t) { return () -> "chart '" + t + "' on black"; }
}

public class Example2 {
    public static void main(String[] args) {
        for (String ch : List.of("sms", "email", "whatsapp")) System.out.println(NotificationFactory.create(ch).send("98xxxxxx10", "bill generated"));
        for (UiFactory ui : List.of(new LightTheme(), new DarkTheme()))      // the whole family changes together
            System.out.println(ui.button("Pay now").render() + " | " + ui.chart("Monthly usage").render());
    }
}
```

### Example 3: Builder for an object with many optional parameters  ([`Example3.java`](Example3.java))

```java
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
```

## Practice

1. Write a `Pizza` builder with size (required), toppings and extra cheese.
2. Create a `ShapeFactory.create("circle", 2.0)` factory method.
3. Why is the enum singleton safe against reflection and serialization attacks?
4. Find three builder-style APIs in the JDK.

---

[⬅ Day 108](../Day-108-JDBC-Connecting-Java-to-a-Database/README.md) · [🏠 Home](../README.md) · [Day 110 ➡](../Day-110-Design-Patterns-II-Structural-and-Behavioural-Patterns/README.md)
