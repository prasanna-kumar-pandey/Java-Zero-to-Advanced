// Day 068 · Generics: Generic Classes and Methods
// Type erasure and why raw types are dangerous
// Run: java Example3.java        (or: javac Example3.java && java Example3)
// WARNING EXPECTED: this example deliberately uses a raw type, so javac -Xlint warns about unchecked calls.
import java.util.ArrayList;
import java.util.List;

public class Example3 {
    @SuppressWarnings("rawtypes")
    static void addAnything(List rawList) {
        rawList.add(42);                                        // the compiler can't check this
    }

    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        List<Integer> numbers = new ArrayList<>();
        System.out.println("same class at run time? " + (names.getClass() == numbers.getClass()) + " -> " + names.getClass().getName());

        names.add("Asha");
        addAnything(names);                                     // heap pollution: an Integer inside List<String>
        System.out.println("list now: " + names);
        try {
            String s = names.get(1);                            // the failure happens far from the bug
            System.out.println(s);
        } catch (ClassCastException e) {
            System.out.println("ClassCastException when reading element 1");
        }
    }
}
