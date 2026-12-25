// Day 045 · Constructors, this and Constructor Chaining
// Overloaded constructors with this(...) chaining
// Run: java Example1.java        (or: javac Example1.java && java Example1)
class Motor {
    final String model;
    final double powerKw;
    final int poles;
    final double frequency;

    Motor(String model, double powerKw, int poles, double frequency) {
        this.model = model;
        this.powerKw = powerKw;
        this.poles = poles;
        this.frequency = frequency;
        System.out.println("  main constructor ran for " + model);
    }

    Motor(String model, double powerKw) { this(model, powerKw, 4, 50); }    // default 4 poles, 50 Hz

    Motor(String model) { this(model, 1.5); }

    Motor(Motor other) { this(other.model + "-copy", other.powerKw, other.poles, other.frequency); }  // copy constructor

    double syncSpeedRpm() { return 120 * frequency / poles; }

    @Override
    public String toString() {
        return String.format("%s %.1f kW, %d poles, %.0f Hz -> %.0f rpm", model, powerKw, poles, frequency, syncSpeedRpm());
    }
}

public class Example1 {
    public static void main(String[] args) {
        Motor a = new Motor("IM-A", 7.5, 2, 50);
        Motor b = new Motor("IM-B", 11);
        Motor c = new Motor("IM-C");
        Motor d = new Motor(b);
        for (Motor m : new Motor[] {a, b, c, d}) System.out.println(m);
    }
}
