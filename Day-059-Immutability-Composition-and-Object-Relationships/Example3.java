// Day 059 · Immutability, Composition and Object Relationships
// Association, aggregation and composition in one model
// Run: java Example3.java        (or: javac Example3.java && java Example3)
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
