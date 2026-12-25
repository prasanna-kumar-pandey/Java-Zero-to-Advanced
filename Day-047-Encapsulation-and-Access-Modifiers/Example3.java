// Day 047 · Encapsulation and Access Modifiers
// Changing the internal representation without breaking users
// Run: java Example3.java        (or: javac Example3.java && java Example3)
class Temperature {
    private double kelvin;                         // internal unit can change freely

    private Temperature(double kelvin) {
        if (kelvin < 0) throw new IllegalArgumentException("below absolute zero");
        this.kelvin = kelvin;
    }

    static Temperature ofCelsius(double c) { return new Temperature(c + 273.15); }
    static Temperature ofFahrenheit(double f) { return new Temperature((f - 32) * 5 / 9 + 273.15); }

    double celsius() { return kelvin - 273.15; }
    double fahrenheit() { return celsius() * 9 / 5 + 32; }
    double kelvin() { return kelvin; }

    void warmBy(double degrees) { kelvin += degrees; }
}

public class Example3 {
    public static void main(String[] args) {
        Temperature t = Temperature.ofCelsius(25);
        t.warmBy(10);
        System.out.printf("%.2f C = %.2f F = %.2f K%n", t.celsius(), t.fahrenheit(), t.kelvin());
        Temperature body = Temperature.ofFahrenheit(98.6);
        System.out.printf("body temperature %.1f C%n", body.celsius());
        try { Temperature.ofCelsius(-300); } catch (IllegalArgumentException e) { System.out.println("error: " + e.getMessage()); }
    }
}
