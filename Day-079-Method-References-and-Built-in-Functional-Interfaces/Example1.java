// Day 079 · Method References and Built-in Functional Interfaces
// The four kinds of method references
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

public class Example1 {
    record Meter(String id) { }

    static boolean isValidId(String s) { return s.matches("EM-\\d{3}"); }

    public static void main(String[] args) {
        List<String> raw = List.of("em-101", "EM-202", "bad", "em-303");

        Function<String, String> upper = String::toUpperCase;             // arbitrary object
        Function<String, Meter> toMeter = Meter::new;                      // constructor
        Supplier<List<Meter>> newList = ArrayList::new;                    // constructor (no args)
        BiFunction<String, Integer, Character> charAt = String::charAt;    // arbitrary object, 2 params

        List<Meter> meters = newList.get();
        for (String s : raw) {
            String id = upper.apply(s);
            if (Example1.isValidId(id)) meters.add(toMeter.apply(id));          // static method used directly
        }
        meters.forEach(System.out::println);                               // particular object (System.out)
        System.out.println("charAt(\"Java\", 2) = " + charAt.apply("Java", 2));
        System.out.println("parse with Integer::parseInt: " + raw.stream().filter(s -> s.startsWith("em")).map(s -> s.substring(3)).map(Integer::parseInt).toList());
    }
}
