// Day 045 · Constructors, this and Constructor Chaining
// Returning this for method chaining
// Run: java Example2.java        (or: javac Example2.java && java Example2)
class Invoice {
    private final StringBuilder lines = new StringBuilder();
    private double total;
    private String customer = "walk-in";

    Invoice to(String customer) { this.customer = customer; return this; }

    Invoice add(String item, int qty, double rate) {
        lines.append(String.format("  %-18s %3d x %8.2f = %9.2f%n", item, qty, rate, qty * rate));
        total += qty * rate;
        return this;
    }

    Invoice discount(double percent) {
        double d = total * percent / 100;
        lines.append(String.format("  %-33s -%9.2f%n", "discount " + percent + "%", d));
        total -= d;
        return this;
    }

    void print() { System.out.printf("Invoice for %s%n%s  %-33s %10.2f%n", customer, lines, "TOTAL", total); }
}

public class Example2 {
    public static void main(String[] args) {
        new Invoice().to("Sharma Electricals")
                .add("Solar panel 540W", 6, 13_500)
                .add("Inverter 5 kW", 1, 48_000)
                .add("DC cable (m)", 40, 95)
                .discount(5)
                .print();
    }
}
