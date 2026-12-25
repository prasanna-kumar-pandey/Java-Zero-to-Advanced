// Day 060 · SOLID Principles
// Open/Closed: add new behaviour without editing old code
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.List;

interface DiscountRule {
    double apply(double amount);
    String name();
}

class FestiveDiscount implements DiscountRule {
    public double apply(double a) { return a * 0.90; }
    public String name() { return "festive 10%"; }
}

class BulkDiscount implements DiscountRule {
    public double apply(double a) { return a > 50_000 ? a - 3_000 : a; }
    public String name() { return "bulk Rs 3000"; }
}

class StudentDiscount implements DiscountRule {           // NEW rule: no existing class was modified
    public double apply(double a) { return a * 0.95; }
    public String name() { return "student 5%"; }
}

class Checkout {
    private final List<DiscountRule> rules;
    Checkout(List<DiscountRule> rules) { this.rules = rules; }
    double total(double amount) {
        for (DiscountRule r : rules) {
            double next = r.apply(amount);
            System.out.printf("  %-14s %10.2f -> %10.2f%n", r.name(), amount, next);
            amount = next;
        }
        return amount;
    }
}

public class Example2 {
    public static void main(String[] args) {
        Checkout c = new Checkout(List.of(new FestiveDiscount(), new BulkDiscount(), new StudentDiscount()));
        System.out.printf("payable %.2f%n", c.total(62_000));
    }
}
