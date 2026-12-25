// Day 061 · Object Cloning, Copy Constructors and Shallow vs Deep Copy
// Shallow vs deep copy with copy constructors
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.ArrayList;
import java.util.List;

class Order {
    final String customer;
    final List<String> items;

    Order(String customer, List<String> items) { this.customer = customer; this.items = items; }

    static Order shallowCopy(Order o) { return new Order(o.customer, o.items); }                 // shares the list
    static Order deepCopy(Order o) { return new Order(o.customer, new ArrayList<>(o.items)); }  // own list
}

public class Example1 {
    public static void main(String[] args) {
        Order original = new Order("Yash", new ArrayList<>(List.of("router", "switch")));
        Order shallow = Order.shallowCopy(original);
        Order deep = Order.deepCopy(original);

        original.items.add("patch cord");
        System.out.println("original: " + original.items);
        System.out.println("shallow : " + shallow.items + "  <- changed too (shared list)");
        System.out.println("deep    : " + deep.items + "  <- independent");
    }
}
