// Day 044 · Classes and Objects
// An array of objects: a small inventory
// Run: java Example3.java        (or: javac Example3.java && java Example3)
class Item {
    String name;
    int quantity;
    double price;

    double value() { return quantity * price; }
}

public class Example3 {
    static Item make(String name, int q, double p) {
        Item it = new Item();
        it.name = name;
        it.quantity = q;
        it.price = p;
        return it;
    }

    public static void main(String[] args) {
        Item[] stock = {
            make("MCB 32A", 40, 185.0),
            make("Copper wire 2.5mm (90 m)", 12, 2350.0),
            make("Energy meter", 8, 1499.0),
            make("LED panel 18W", 55, 420.0),
        };
        double total = 0;
        Item costliest = stock[0];
        for (Item it : stock) {
            System.out.printf("%-26s %4d x %8.2f = %10.2f%n", it.name, it.quantity, it.price, it.value());
            total += it.value();
            if (it.value() > costliest.value()) costliest = it;
        }
        System.out.printf("total stock value Rs %.2f, biggest share: %s%n", total, costliest.name);
    }
}
