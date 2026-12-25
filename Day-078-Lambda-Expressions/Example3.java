// Day 078 · Lambda Expressions
// Passing behaviour as a parameter (strategy with lambdas)
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.List;
import java.util.function.DoubleUnaryOperator;

public class Example3 {
    static double integrate(DoubleUnaryOperator f, double a, double b, int n) {   // trapezoidal rule
        double h = (b - a) / n, sum = (f.applyAsDouble(a) + f.applyAsDouble(b)) / 2;
        for (int i = 1; i < n; i++) sum += f.applyAsDouble(a + i * h);
        return sum * h;
    }

    record Signal(String name, DoubleUnaryOperator fn) { }

    public static void main(String[] args) {
        List<Signal> signals = List.of(
            new Signal("x^2", x -> x * x),
            new Signal("sin(x)", Math::sin),
            new Signal("rectified sine |sin(100 pi t)|", t -> Math.abs(Math.sin(100 * Math.PI * t))));
        System.out.printf("integral of %s over [0, 3]    = %.5f%n", signals.get(0).name(), integrate(signals.get(0).fn(), 0, 3, 1000));
        System.out.printf("integral of %s over [0, pi] = %.5f%n", signals.get(1).name(), integrate(signals.get(1).fn(), 0, Math.PI, 1000));
        double avg = integrate(signals.get(2).fn(), 0, 0.02, 10_000) / 0.02;
        System.out.printf("average of %s = %.4f (theory 2/pi = %.4f)%n", signals.get(2).name(), avg, 2 / Math.PI);
    }
}
