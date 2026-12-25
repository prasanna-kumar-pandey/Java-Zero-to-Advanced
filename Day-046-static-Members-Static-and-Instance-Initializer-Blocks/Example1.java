// Day 046 · static Members, Static and Instance Initializer Blocks
// Counting objects with a static field
// Run: java Example1.java        (or: javac Example1.java && java Example1)
class Ticket {
    private static int nextNumber = 1001;
    private static int issued = 0;
    static final String COUNTER = "Ambala Cantt";

    final int number;
    final String passenger;

    Ticket(String passenger) {
        this.passenger = passenger;
        this.number = nextNumber++;
        issued++;
    }

    static int issued() { return issued; }

    @Override
    public String toString() { return "Ticket " + number + " for " + passenger + " at " + COUNTER; }
}

public class Example1 {
    public static void main(String[] args) {
        System.out.println("issued so far: " + Ticket.issued());
        Ticket a = new Ticket("Ritu");
        Ticket b = new Ticket("Sameer");
        Ticket c = new Ticket("Tanya");
        System.out.println(a + "\n" + b + "\n" + c);
        System.out.println("issued so far: " + Ticket.issued());
    }
}
