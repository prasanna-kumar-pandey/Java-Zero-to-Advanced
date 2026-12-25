// Day 068 · Generics: Generic Classes and Methods
// A generic class and a generic pair
// Run: java Example1.java        (or: javac Example1.java && java Example1)
class Box<T> {
    private T value;
    Box(T value) { this.value = value; }
    T get() { return value; }
    void set(T value) { this.value = value; }
    boolean isEmpty() { return value == null; }
    @Override public String toString() { return "Box[" + value + "]"; }
}

record Pair<K, V>(K first, V second) {
    <R> Pair<K, R> withSecond(R newSecond) { return new Pair<>(first, newSecond); }
}

public class Example1 {
    public static void main(String[] args) {
        Box<String> name = new Box<>("Prasanna");
        Box<Double> voltage = new Box<>(230.5);
        Box<int[]> readings = new Box<>(new int[] {1, 2, 3});
        String n = name.get();                                 // no cast needed
        double v = voltage.get();                              // unboxing
        System.out.println(name + " " + voltage + " length of n " + n.length() + ", v*2 " + v * 2 + ", array length " + readings.get().length);
        // name.set(42);   error: incompatible types: int cannot be converted to String

        Pair<String, Integer> p = new Pair<>("EM-7", 1520);
        Pair<String, Double> q = p.withSecond(1520.75);
        System.out.println(p + " -> " + q);
    }
}
