// Day 079 · Method References and Built-in Functional Interfaces
// Predicate, Function, Consumer and Supplier in action
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.List;
import java.util.Random;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class Example2 {
    public static void main(String[] args) {
        Random rnd = new Random(11);
        Supplier<Double> voltageSensor = () -> 220 + rnd.nextDouble() * 30;
        Predicate<Double> tooHigh = v -> v > 242;
        Predicate<Double> tooLow = v -> v < 225;
        Predicate<Double> healthy = tooHigh.or(tooLow).negate();
        Function<Double, String> label = v -> String.format("%.1f V", v);
        UnaryOperator<Double> calibrate = v -> v * 0.995;
        BinaryOperator<Double> maxOp = BinaryOperator.maxBy(Double::compare);
        Consumer<String> log = msg -> System.out.println("[log] " + msg);
        Consumer<String> alarm = msg -> { if (msg.contains("ALARM")) System.out.println("      >>> notify operator"); };

        double max = 0;
        for (int i = 0; i < 6; i++) {
            double v = calibrate.apply(voltageSensor.get());
            max = maxOp.apply(max, v);
            log.andThen(alarm).accept(label.apply(v) + (healthy.test(v) ? " ok" : " ALARM"));
        }
        System.out.println("max reading " + label.apply(max));
        System.out.println("Predicate.not on a list: " + List.of("a", "", "b", " ").stream().filter(Predicate.not(String::isBlank)).toList());
    }
}
