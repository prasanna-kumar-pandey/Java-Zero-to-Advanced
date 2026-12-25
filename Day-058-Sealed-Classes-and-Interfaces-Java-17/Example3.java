// Day 058 · Sealed Classes and Interfaces (Java 17)
// sealed, final and non-sealed subclasses
// Run: java Example3.java        (or: javac Example3.java && java Example3)
sealed abstract class Vehicle permits Car, Truck, Bike {
    abstract int wheels();
}
final class Car extends Vehicle { int wheels() { return 4; } }
sealed class Truck extends Vehicle permits TipperTruck { int wheels() { return 6; } }
final class TipperTruck extends Truck { @Override int wheels() { return 10; } }
non-sealed class Bike extends Vehicle { int wheels() { return 2; } }
class ElectricBike extends Bike { }                     // allowed: Bike is non-sealed

public class Example3 {
    public static void main(String[] args) {
        Vehicle[] vs = {new Car(), new Truck(), new TipperTruck(), new Bike(), new ElectricBike()};
        for (Vehicle v : vs) System.out.println(v.getClass().getSimpleName() + ": " + v.wheels() + " wheels");
        System.out.print("permitted subclasses of Vehicle:");
        for (Class<?> c : Vehicle.class.getPermittedSubclasses()) System.out.print(" " + c.getSimpleName());
        System.out.println();
    }
}
