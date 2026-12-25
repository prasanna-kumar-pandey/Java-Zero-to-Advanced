// Day 056 · Enums
// An enum with fields, a constructor and methods
// Run: java Example1.java        (or: javac Example1.java && java Example1)
enum Tariff {
    DOMESTIC("Domestic", 4.5, 100),
    COMMERCIAL("Commercial", 7.8, 250),
    INDUSTRIAL("Industrial", 6.9, 1200),
    AGRICULTURE("Agriculture", 1.2, 0);

    private final String label;
    private final double ratePerUnit;
    private final double fixedCharge;

    Tariff(String label, double rate, double fixed) {        // enum constructors are always private
        this.label = label;
        this.ratePerUnit = rate;
        this.fixedCharge = fixed;
    }

    double bill(double units) { return fixedCharge + units * ratePerUnit; }

    String label() { return label; }
}

public class Example1 {
    public static void main(String[] args) {
        for (Tariff t : Tariff.values())
            System.out.printf("%d %-11s %-12s 500 units -> Rs %,9.2f%n", t.ordinal(), t, t.label(), t.bill(500));
        Tariff t = Tariff.valueOf("COMMERCIAL");
        System.out.println("valueOf: " + t + ", name() " + t.name() + ", same object? " + (t == Tariff.COMMERCIAL));
        try { Tariff.valueOf("Hostel"); } catch (IllegalArgumentException e) { System.out.println("bad name: " + e.getMessage()); }
    }
}
