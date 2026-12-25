// Day 051 · Abstract Classes
// Abstract class with abstract and concrete methods
// Run: java Example1.java        (or: javac Example1.java && java Example1)
abstract class PowerPlant {
    private final String name;
    protected final double capacityMw;

    protected PowerPlant(String name, double capacityMw) { this.name = name; this.capacityMw = capacityMw; }

    abstract double capacityFactor();               // each type decides
    abstract double co2TonnesPerMwh();

    double annualEnergyMwh() { return capacityMw * capacityFactor() * 8760; }   // shared code

    final String summary() {
        return String.format("%-16s %6.0f MW  CF %4.0f%%  %,10.0f MWh/yr  CO2 %,9.0f t", name, capacityMw,
                capacityFactor() * 100, annualEnergyMwh(), annualEnergyMwh() * co2TonnesPerMwh());
    }
}

class CoalPlant extends PowerPlant {
    CoalPlant(String n, double mw) { super(n, mw); }
    double capacityFactor() { return 0.62; }
    double co2TonnesPerMwh() { return 0.95; }
}

class SolarPark extends PowerPlant {
    SolarPark(String n, double mw) { super(n, mw); }
    double capacityFactor() { return 0.21; }
    double co2TonnesPerMwh() { return 0; }
}

class HydroPlant extends PowerPlant {
    private final boolean monsoonYear;
    HydroPlant(String n, double mw, boolean monsoonYear) { super(n, mw); this.monsoonYear = monsoonYear; }
    double capacityFactor() { return monsoonYear ? 0.48 : 0.36; }
    double co2TonnesPerMwh() { return 0.01; }
}

public class Example1 {
    public static void main(String[] args) {
        PowerPlant[] fleet = {new CoalPlant("Thermal Unit 5", 500), new SolarPark("Desert Solar", 300), new HydroPlant("Valley Hydro", 240, true)};
        for (PowerPlant p : fleet) System.out.println(p.summary());
        // PowerPlant p = new PowerPlant("x", 1);   error: PowerPlant is abstract; cannot be instantiated
    }
}
