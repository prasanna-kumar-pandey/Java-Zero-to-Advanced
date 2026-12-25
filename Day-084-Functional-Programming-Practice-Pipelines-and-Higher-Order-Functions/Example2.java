// Day 084 · Functional Programming Practice: Pipelines and Higher-Order Functions
// Functions that create functions: currying, factories and memoization
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;

public class Example2 {
    static Predicate<String> lengthBetween(int lo, int hi) { return s -> s.length() >= lo && s.length() <= hi; }
    static Predicate<String> matches(String regex) { return s -> s.matches(regex); }

    static <T, R> Function<T, R> memoize(Function<T, R> f) {
        Map<T, R> cache = new HashMap<>();
        return x -> cache.computeIfAbsent(x, f);
    }

    public static void main(String[] args) {
        Function<Double, Function<Double, Double>> power = v -> i -> v * i;         // curried
        Function<Double, Double> at230 = power.apply(230.0);
        System.out.println("P at 230 V for 5 A and 13 A: " + at230.apply(5.0) + ", " + at230.apply(13.0));

        Predicate<String> username = lengthBetween(4, 12).and(matches("[a-z][a-z0-9_]*"));
        for (String u : new String[] {"prasanna_k", "ab", "9lives", "grid_master_2026"}) System.out.println(u + " valid? " + username.test(u));

        int[] calls = {0};
        Function<Integer, Long> slowSquare = n -> { calls[0]++; return (long) n * n; };
        Function<Integer, Long> fast = memoize(slowSquare);
        long sum = 0;
        for (int i = 0; i < 1000; i++) sum += fast.apply(i % 10);
        System.out.println("sum " + sum + " computed with only " + calls[0] + " real calls");
    }
}
