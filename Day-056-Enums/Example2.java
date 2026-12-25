// Day 056 · Enums
// Constant-specific methods and an exhaustive switch
// Run: java Example2.java        (or: javac Example2.java && java Example2)
enum Operation {
    ADD("+") { double apply(double a, double b) { return a + b; } },
    SUBTRACT("-") { double apply(double a, double b) { return a - b; } },
    MULTIPLY("*") { double apply(double a, double b) { return a * b; } },
    DIVIDE("/") { double apply(double a, double b) { return a / b; } };

    final String symbol;
    Operation(String s) { symbol = s; }
    abstract double apply(double a, double b);         // every constant must implement it
}

enum TrafficLight { RED, YELLOW, GREEN }

public class Example2 {
    static TrafficLight next(TrafficLight l) {
        return switch (l) {                             // covers every constant: no default needed
            case RED -> TrafficLight.GREEN;
            case GREEN -> TrafficLight.YELLOW;
            case YELLOW -> TrafficLight.RED;
        };
    }

    public static void main(String[] args) {
        for (Operation op : Operation.values()) System.out.println("12 " + op.symbol + " 4 = " + op.apply(12, 4));
        TrafficLight l = TrafficLight.RED;
        StringBuilder cycle = new StringBuilder();
        for (int i = 0; i < 5; i++) { cycle.append(l).append(" -> "); l = next(l); }
        System.out.println(cycle.append(l));
    }
}
