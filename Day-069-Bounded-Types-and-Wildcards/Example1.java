// Day 069 · Bounded Types and Wildcards
// Upper-bounded types: summing any kind of number
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.List;

public class Example1 {
    static double sum(List<? extends Number> nums) {          // List<Integer>, List<Double>, ...
        double s = 0;
        for (Number n : nums) s += n.doubleValue();
        return s;
    }

    static <T extends Number & Comparable<T>> T largest(List<T> list) {   // two bounds
        T best = list.get(0);
        for (T x : list) if (x.compareTo(best) > 0) best = x;
        return best;
    }

    public static void main(String[] args) {
        List<Integer> units = List.of(120, 85, 240);
        List<Double> volts = List.of(229.5, 231.2, 230.0);
        List<Long> bytes = List.of(1_000_000_000L, 2_500_000_000L);
        System.out.println("sum ints " + sum(units) + ", sum doubles " + sum(volts) + ", sum longs " + sum(bytes));
        System.out.println("largest " + largest(units) + ", " + largest(volts));
        // List<Number> nums = units;   error: List<Integer> is not a List<Number>
    }
}
