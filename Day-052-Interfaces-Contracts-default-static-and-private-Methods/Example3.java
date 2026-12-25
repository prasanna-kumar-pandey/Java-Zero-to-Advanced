// Day 052 · Interfaces: Contracts, default, static and private Methods
// A custom functional interface with lambdas
// Run: java Example3.java        (or: javac Example3.java && java Example3)
@FunctionalInterface
interface TariffRule {
    double bill(double units);

    default TariffRule plusFixedCharge(double fixed) { return u -> bill(u) + fixed; }    // combine behaviour
}

public class Example3 {
    public static void main(String[] args) {
        TariffRule flat = units -> units * 6.5;
        TariffRule slab = units -> {
            double b = 0;
            b += Math.min(units, 100) * 3.0;
            if (units > 100) b += (Math.min(units, 300) - 100) * 5.5;
            if (units > 300) b += (units - 300) * 7.8;
            return b;
        };
        TariffRule slabWithFixed = slab.plusFixedCharge(120);

        for (double u : new double[] {80, 250, 520}) {
            System.out.printf("%5.0f units: flat %8.2f | slab %8.2f | slab + fixed %8.2f%n", u, flat.bill(u), slab.bill(u), slabWithFixed.bill(u));
        }
    }
}
