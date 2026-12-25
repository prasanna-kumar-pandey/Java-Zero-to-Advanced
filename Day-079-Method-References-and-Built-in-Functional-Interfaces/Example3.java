// Day 079 · Method References and Built-in Functional Interfaces
// Composing functions into a pipeline
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.List;
import java.util.function.Function;
import java.util.function.IntBinaryOperator;
import java.util.function.IntPredicate;
import java.util.function.ToIntFunction;

public class Example3 {
    public static void main(String[] args) {
        Function<String, String> trim = String::strip;
        Function<String, String> lower = String::toLowerCase;
        Function<String, String> noSpaces = s -> s.replaceAll("\\s+", "-");
        Function<String, String> slug = trim.andThen(lower).andThen(noSpaces);
        System.out.println("slug: " + slug.apply("   Java Zero To Advanced  Course "));

        Function<Double, Double> addTax = x -> x * 1.18;
        Function<Double, Double> discount = x -> x - 100;
        System.out.println("discount then tax: " + addTax.compose(discount).apply(1000.0));
        System.out.println("tax then discount: " + addTax.andThen(discount).apply(1000.0));
        System.out.println("identity: " + Function.<String>identity().apply("same"));

        IntPredicate even = n -> n % 2 == 0;
        IntBinaryOperator gcd = (a, b) -> { while (b != 0) { int t = b; b = a % b; a = t; } return a; };
        ToIntFunction<String> len = String::length;
        System.out.println("even(10) " + even.test(10) + ", gcd(84, 36) " + gcd.applyAsInt(84, 36) + ", len " + List.of("abc", "de").stream().mapToInt(len).sum());
    }
}
