// Day 083 · Optional: Avoiding NullPointerException
// orElse vs orElseGet, and OptionalDouble
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.Optional;
import java.util.stream.DoubleStream;

public class Example3 {
    static String expensiveDefault() {
        System.out.println("   (expensive default computed)");
        return "default";
    }

    public static void main(String[] args) {
        Optional<String> present = Optional.of("cached value");
        System.out.println("orElse    : " + present.orElse(expensiveDefault()));         // default computed anyway!
        System.out.println("orElseGet : " + present.orElseGet(Example3::expensiveDefault));  // not computed

        double avgEmpty = DoubleStream.empty().average().orElse(Double.NaN);
        System.out.println("average of nothing = " + avgEmpty + ", of 2,4,9 = " + DoubleStream.of(2, 4, 9).average().getAsDouble());
        System.out.println("Optional.stream count: " + Optional.of(5).stream().count() + " / " + Optional.empty().stream().count());
    }
}
