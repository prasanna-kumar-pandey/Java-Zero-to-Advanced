// Day 006 · Variables: Declaration, Initialization, Scope and var
// Using var for local variables
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.ArrayList;
import java.util.HashMap;

public class Example3 {
    public static void main(String[] args) {
        var count = 10;                          // int
        var price = 99.5;                        // double
        var college = "NIT Kurukshetra";         // String
        var marks = new ArrayList<Integer>();    // ArrayList<Integer>
        marks.add(91);
        marks.add(78);
        var cityPins = new HashMap<String, Integer>();
        cityPins.put("Kurukshetra", 136119);

        System.out.println(count + " " + price + " " + college + " " + marks + " " + cityPins);
        System.out.println("college is a " + ((Object) college).getClass().getSimpleName());
        // count = "ten";   compile error: var does not make Java dynamically typed
    }
}
