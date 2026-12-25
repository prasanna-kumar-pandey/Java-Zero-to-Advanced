# Day 059 · Immutability, Composition and Object Relationships

_Object-Oriented Programming_

## Immutable classes
Rules: class `final` (or private constructor), all fields `private final`, no setters, deep-copy mutable inputs and outputs, "modifying" methods return a **new** object (`withX(...)`).

Benefits: thread-safe without locks, safe to share and cache, safe as map keys, simpler reasoning. Examples: `String`, `Integer`, `LocalDate`, `BigDecimal`, records.

## Relationships between objects
| Relationship | Meaning | Example |
|--------------|---------|---------|
| **Association** | uses / knows | a Doctor treats Patients |
| **Aggregation** (weak HAS-A) | the part can live on its own | a Department has Professors |
| **Composition** (strong HAS-A) | the part lives and dies with the whole | a House has Rooms |
| **Inheritance** (IS-A) | specialisation | a Car is a Vehicle |

## Favour composition over inheritance
Inheritance couples classes tightly (changes in the parent break children, the "fragile base class"). Composition plus interfaces lets you swap parts at run time (a car with a petrol engine or an electric motor).

## Examples

### Example 1: Writing an immutable class correctly  ([`Example1.java`](Example1.java))

```java
import java.util.ArrayList;
import java.util.List;

final class Route {
    private final String name;
    private final List<String> stops;

    Route(String name, List<String> stops) {
        this.name = name;
        this.stops = new ArrayList<>(stops);            // defensive copy IN
    }

    String name() { return name; }
    List<String> stops() { return List.copyOf(stops); }   // unmodifiable copy OUT

    Route withStop(String stop) {                         // "modification" returns a new object
        List<String> more = new ArrayList<>(stops);
        more.add(stop);
        return new Route(name, more);
    }

    @Override public String toString() { return name + " " + stops; }
}

public class Example1 {
    public static void main(String[] args) {
        List<String> input = new ArrayList<>(List.of("Kurukshetra", "Pipli", "Shahabad"));
        Route r1 = new Route("Bus 22", input);
        input.add("HACKED");                                // does not affect r1
        try { r1.stops().add("HACKED"); } catch (UnsupportedOperationException e) { System.out.println("stops() is read-only"); }
        Route r2 = r1.withStop("Ambala");
        System.out.println("r1 = " + r1);
        System.out.println("r2 = " + r2);
    }
}
```

### Example 2: Composition: swapping parts behind an interface  ([`Example2.java`](Example2.java))

```java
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
```

### Example 3: Association, aggregation and composition in one model  ([`Example3.java`](Example3.java))

```java
import java.util.ArrayList;
import java.util.List;

class Professor {                                    // exists on its own
    final String name;
    Professor(String n) { name = n; }
}

class Room {                                         // only meaningful inside a Building
    final String number;
    final int seats;
    Room(String number, int seats) { this.number = number; this.seats = seats; }
}

class Building {                                     // COMPOSITION: creates and owns its rooms
    final String name;
    private final List<Room> rooms = new ArrayList<>();
    Building(String name, int floors, int roomsPerFloor) {
        this.name = name;
        for (int f = 1; f <= floors; f++)
            for (int r = 1; r <= roomsPerFloor; r++) rooms.add(new Room(f + "0" + r, 60));
    }
    int capacity() { return rooms.stream().mapToInt(r -> r.seats).sum(); }
    int roomCount() { return rooms.size(); }
}

class Department {                                   // AGGREGATION: professors are passed in, they outlive it
    final String name;
    final List<Professor> faculty = new ArrayList<>();
    Building building;                               // ASSOCIATION: just knows a building
    Department(String name) { this.name = name; }
}

public class Example3 {
    public static void main(String[] args) {
        Professor p1 = new Professor("Dr. Asha Rao"), p2 = new Professor("Dr. Vikram Sethi");
        Building block = new Building("EE Block", 3, 4);
        Department ee = new Department("Electrical");
        ee.faculty.add(p1);
        ee.faculty.add(p2);
        ee.building = block;
        System.out.println(ee.name + " in " + ee.building.name + " (" + block.roomCount() + " rooms, " + block.capacity() + " seats)");
        ee.faculty.forEach(p -> System.out.println("  faculty: " + p.name));
        ee = null;                                    // the department is gone...
        System.out.println("professor still exists: " + p1.name);
    }
}
```

## Practice

1. Make an immutable `Money` class with `plus` and `minus` returning new objects.
2. Model a `Computer` composed of `CPU`, `RAM` and `Storage`.
3. Rewrite a `Square extends Rectangle` design with composition and explain the problem with setters.
4. Identify the relationship: Library–Book, Order–OrderLine, Teacher–Student.

---

[⬅ Day 058](../Day-058-Sealed-Classes-and-Interfaces-Java-17/README.md) · [🏠 Home](../README.md) · [Day 060 ➡](../Day-060-SOLID-Principles/README.md)
