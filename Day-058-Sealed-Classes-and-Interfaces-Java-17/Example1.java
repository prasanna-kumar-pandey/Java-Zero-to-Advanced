// Day 058 · Sealed Classes and Interfaces (Java 17)
// A sealed hierarchy with an exhaustive switch
// Run: java Example1.java        (or: javac Example1.java && java Example1)
sealed interface Payment permits Upi, Card, Cash { }
record Upi(String vpa, double amount) implements Payment { }
record Card(String last4, double amount, boolean international) implements Payment { }
record Cash(double amount) implements Payment { }

public class Example1 {
    static double fee(Payment p) {
        return switch (p) {                       // no default: the compiler knows every case
            case Upi u -> 0;
            case Card c when c.international() -> c.amount() * 0.035;
            case Card c -> c.amount() * 0.018;
            case Cash c -> c.amount() > 200_000 ? Double.NaN : 0;   // cash limit
        };
    }

    static String describe(Payment p) {
        return switch (p) {
            case Upi(String vpa, double amt) -> "UPI " + vpa + " Rs " + amt;
            case Card(String l4, double amt, boolean intl) -> "card *" + l4 + (intl ? " (intl)" : "") + " Rs " + amt;
            case Cash(double amt) -> "cash Rs " + amt;
        };
    }

    public static void main(String[] args) {
        Payment[] payments = {new Upi("shop@okbank", 1250), new Card("4821", 18_000, false), new Card("9913", 18_000, true), new Cash(500)};
        for (Payment p : payments) System.out.printf("%-34s fee Rs %.2f%n", describe(p), fee(p));
    }
}
