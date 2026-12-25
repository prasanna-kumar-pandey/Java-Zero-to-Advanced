// Day 078 · Lambda Expressions
// Lambdas with different shapes and capturing variables
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

public class Example2 {
    interface TriFunction<A, B, C, R> { R apply(A a, B b, C c); }

    public static void main(String[] args) {
        double tariff = 7.25;                                       // captured (effectively final)
        Function<Double, Double> bill = units -> units * tariff;
        BiFunction<Double, Double, Double> power = (v, i) -> v * i;
        Supplier<String> stamp = () -> "generated at T+" + System.nanoTime() % 1000;
        TriFunction<Double, Double, Double, Double> threePhase = (vl, il, pf) -> {
            double p = Math.sqrt(3) * vl * il * pf;                  // block body with return
            return Math.round(p) / 1000.0;
        };

        System.out.println("bill for 320 units = " + bill.apply(320.0));
        System.out.println("power 230 V x 12 A = " + power.apply(230.0, 12.0) + " W");
        System.out.println("three-phase 415 V, 30 A, 0.85 = " + threePhase.apply(415.0, 30.0, 0.85) + " kW");
        System.out.println(stamp.get().startsWith("generated") ? "supplier works" : "?");
    }
}
