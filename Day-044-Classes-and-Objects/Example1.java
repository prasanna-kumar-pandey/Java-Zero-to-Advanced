// Day 044 · Classes and Objects
// A first class with fields and methods
// Run: java Example1.java        (or: javac Example1.java && java Example1)
class Transformer {
    String id;
    double ratingKva;
    double loadKva;

    double loadPercent() { return 100 * loadKva / ratingKva; }

    boolean overloaded() { return loadKva > ratingKva; }

    void addLoad(double kva) { loadKva += kva; }

    String describe() {
        return String.format("%s: %.0f/%.0f kVA (%.1f%%)%s", id, loadKva, ratingKva, loadPercent(), overloaded() ? " OVERLOADED" : "");
    }
}

public class Example1 {
    public static void main(String[] args) {
        Transformer t1 = new Transformer();
        t1.id = "TR-01";
        t1.ratingKva = 250;
        t1.loadKva = 180;

        Transformer t2 = new Transformer();
        t2.id = "TR-02";
        t2.ratingKva = 100;
        t2.addLoad(60);
        t2.addLoad(55);

        System.out.println(t1.describe());
        System.out.println(t2.describe());

        Transformer alias = t1;          // same object, two references
        alias.addLoad(30);
        System.out.println("through t1 after change via alias: " + t1.describe());
        System.out.println("t1 == alias: " + (t1 == alias) + ", t1 == t2: " + (t1 == t2));
    }
}
