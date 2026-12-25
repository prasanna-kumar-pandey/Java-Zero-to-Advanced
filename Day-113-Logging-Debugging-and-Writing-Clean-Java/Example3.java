// Day 113 · Logging, Debugging and Writing Clean Java
// Refactoring messy code into clean code
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.List;

public class Example3 {
    // BEFORE: unclear names, magic numbers, one long method
    static double c(double u, int t) {
        double r = 0;
        if (t == 1) { if (u > 100) r = 100 * 3 + (u - 100) * 5.5; else r = u * 3; r = r + 50; }
        else if (t == 2) { r = u * 7.8 + 250; }
        return r * 1.05;
    }

    // AFTER: named constants, an enum, small methods, one responsibility each
    enum ConsumerType {
        DOMESTIC(50) { double energyCharge(double units) { return slab(units, 100, 3.0, 5.5); } },
        COMMERCIAL(250) { double energyCharge(double units) { return units * 7.8; } };

        final double fixedCharge;
        ConsumerType(double fixedCharge) { this.fixedCharge = fixedCharge; }
        abstract double energyCharge(double units);
    }

    static final double ELECTRICITY_DUTY = 0.05;

    static double slab(double units, double slabLimit, double lowRate, double highRate) {
        return Math.min(units, slabLimit) * lowRate + Math.max(0, units - slabLimit) * highRate;
    }

    static double monthlyBill(double units, ConsumerType type) {
        double beforeDuty = type.energyCharge(units) + type.fixedCharge;
        return beforeDuty * (1 + ELECTRICITY_DUTY);
    }

    public static void main(String[] args) {
        for (double units : List.of(80.0, 250.0)) {
            System.out.printf("%.0f units: old domestic %.2f = new %.2f | old commercial %.2f = new %.2f%n",
                units, c(units, 1), monthlyBill(units, ConsumerType.DOMESTIC), c(units, 2), monthlyBill(units, ConsumerType.COMMERCIAL));
        }
        System.out.println("same results, but the new version explains itself");
    }
}
