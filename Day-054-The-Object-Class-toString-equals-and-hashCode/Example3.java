// Day 054 · The Object Class: toString, equals and hashCode
// getClass vs instanceof in equals, and the equals contract
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.Objects;

class Money {
    final long paise;
    final String currency;
    Money(long paise, String currency) { this.paise = paise; this.currency = currency; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;     // strict: subclasses are never equal
        Money m = (Money) o;
        return paise == m.paise && Objects.equals(currency, m.currency);
    }

    @Override public int hashCode() { return Objects.hash(paise, currency); }
    @Override public String toString() { return String.format("%s %d.%02d", currency, paise / 100, paise % 100); }
}

public class Example3 {
    public static void main(String[] args) {
        Money a = new Money(15050, "INR"), b = new Money(15050, "INR"), c = new Money(15050, "INR");
        System.out.println(a + " reflexive " + a.equals(a) + ", symmetric " + (a.equals(b) == b.equals(a))
                + ", transitive " + (a.equals(b) && b.equals(c) && a.equals(c)) + ", null " + a.equals(null));
        System.out.println("different currency: " + a.equals(new Money(15050, "USD")));
        System.out.println("getClass: " + a.getClass().getName());
    }
}
