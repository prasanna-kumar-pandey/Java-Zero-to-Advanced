// Day 052 · Interfaces: Contracts, default, static and private Methods
// A class implementing several interfaces
// Run: java Example1.java        (or: javac Example1.java && java Example1)
interface Switchable {
    void turnOn();
    void turnOff();
    boolean isOn();
}

interface Metered {
    double energyKwh();
    default double costRs(double tariff) { return energyKwh() * tariff; }
}

interface Dimmable extends Switchable {             // interfaces can extend interfaces
    void setLevel(int percent);
}

class SmartLamp implements Dimmable, Metered {
    private boolean on;
    private int level = 100;
    private double kwh;
    private final double watts;

    SmartLamp(double watts) { this.watts = watts; }

    public void turnOn() { on = true; }
    public void turnOff() { on = false; }
    public boolean isOn() { return on; }
    public void setLevel(int percent) { level = Math.max(0, Math.min(100, percent)); }
    public double energyKwh() { return kwh; }

    void run(double hours) { if (on) kwh += watts * level / 100.0 * hours / 1000; }
}

public class Example1 {
    public static void main(String[] args) {
        SmartLamp lamp = new SmartLamp(12);
        lamp.turnOn();
        lamp.run(5);
        lamp.setLevel(40);
        lamp.run(10);
        lamp.turnOff();
        lamp.run(8);
        System.out.printf("energy %.3f kWh, cost Rs %.2f%n", lamp.energyKwh(), lamp.costRs(7.5));

        Switchable s = lamp;                      // use it through any of its interfaces
        Metered m = lamp;
        System.out.println("on? " + s.isOn() + ", metered " + m.energyKwh() + ", Dimmable? " + (lamp instanceof Dimmable));
    }
}
