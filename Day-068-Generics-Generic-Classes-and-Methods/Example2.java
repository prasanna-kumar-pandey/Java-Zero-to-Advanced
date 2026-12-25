// Day 068 · Generics: Generic Classes and Methods
// Generic methods: swap, max, and a counting method
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Example2 {
    static <T> void swap(T[] arr, int i, int j) { T t = arr[i]; arr[i] = arr[j]; arr[j] = t; }

    static <T extends Comparable<T>> T max(List<T> list) {          // bounded: T must be comparable
        T best = list.get(0);
        for (T x : list) if (x.compareTo(best) > 0) best = x;
        return best;
    }

    static <T> int count(List<T> list, Predicate<T> test) {
        int c = 0;
        for (T x : list) if (test.test(x)) c++;
        return c;
    }

    @SafeVarargs
    static <T> List<T> listOf(T... items) {
        List<T> out = new java.util.ArrayList<>();
        for (T item : items) out.add(item);
        return out;
    }

    public static void main(String[] args) {
        String[] phases = {"R", "Y", "B"};
        swap(phases, 0, 2);
        System.out.println(Arrays.toString(phases));
        System.out.println("max int: " + max(List.of(42, 7, 99, 13)) + ", max string: " + max(List.of("pear", "apple", "zucchini")));
        System.out.println("count > 50: " + count(List.of(42, 7, 99, 13, 61), x -> x > 50));
        System.out.println("explicit type argument: " + Example2.<Double>listOf(1.5, 2.5));
    }
}
