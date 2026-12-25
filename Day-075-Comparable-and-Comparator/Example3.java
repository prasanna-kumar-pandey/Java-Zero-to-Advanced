// Day 075 · Comparable and Comparator
// nullsFirst, reverseOrder and the subtraction overflow bug
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Example3 {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(Arrays.asList("Veer", null, "anil", "Bela", null, "chetan"));
        names.sort(Comparator.nullsFirst(String.CASE_INSENSITIVE_ORDER));
        System.out.println("nullsFirst, case-insensitive: " + names);
        names.sort(Comparator.nullsLast(Comparator.<String>naturalOrder().reversed()));
        System.out.println("nullsLast, reverse natural  : " + names);

        Integer[] values = {Integer.MAX_VALUE, -10, Integer.MIN_VALUE, 5};
        Integer[] wrong = values.clone(), right = values.clone();
        Arrays.sort(wrong, (a, b) -> a - b);                     // overflows!
        Arrays.sort(right, Integer::compare);
        System.out.println("with a - b      : " + Arrays.toString(wrong));
        System.out.println("Integer.compare : " + Arrays.toString(right));
    }
}
