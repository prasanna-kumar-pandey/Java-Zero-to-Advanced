// Day 059 · Immutability, Composition and Object Relationships
// Composition: swapping parts behind an interface
// Run: java Example2.java        (or: javac Example2.java && java Example2)
interface PowerSource {
    String type();
    double costPerKm();
}

class PetrolEngine implements PowerSource {
    public String type() { return "petrol"; }
    public double costPerKm() { return 105.0 / 16; }        // Rs per litre / km per litre
}

class ElectricMotor implements PowerSource {
    public String type() { return "electric"; }
    public double costPerKm() { return 8.0 * 0.15; }        // Rs per kWh * kWh per km
}

class Car {
    private final String model;
    private PowerSource power;                               // HAS-A, can be replaced

    Car(String model, PowerSource power) { this.model = model; this.power = power; }

    void convert(PowerSource newPower) { power = newPower; }

    String trip(double km) { return String.format("%s (%s): %.0f km costs Rs %.2f", model, power.type(), km, km * power.costPerKm()); }
}

public class Example2 {
    public static void main(String[] args) {
        Car car = new Car("Hatchback", new PetrolEngine());
        System.out.println(car.trip(1200));
        car.convert(new ElectricMotor());                    // impossible with "class Car extends PetrolCar"
        System.out.println(car.trip(1200));
    }
}
