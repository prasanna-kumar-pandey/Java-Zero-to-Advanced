// Day 049 · Inheritance and super
// A three-level hierarchy with super(...)
// Run: java Example1.java        (or: javac Example1.java && java Example1)
class Employee {
    protected final String name;
    protected final double basic;

    Employee(String name, double basic) {
        this.name = name;
        this.basic = basic;
        System.out.println("  Employee constructor: " + name);
    }

    double salary() { return basic + 0.4 * basic; }        // basic + 40% DA

    String info() { return String.format("%-8s %-13s Rs %,10.2f", name, getClass().getSimpleName(), salary()); }
}

class Engineer extends Employee {
    protected final double siteAllowance;

    Engineer(String name, double basic, double siteAllowance) {
        super(name, basic);                                 // must come first
        this.siteAllowance = siteAllowance;
        System.out.println("  Engineer constructor");
    }

    @Override
    double salary() { return super.salary() + siteAllowance; }
}

class ChiefEngineer extends Engineer {
    private final int teamSize;

    ChiefEngineer(String name, double basic, double siteAllowance, int teamSize) {
        super(name, basic, siteAllowance);
        this.teamSize = teamSize;
        System.out.println("  ChiefEngineer constructor");
    }

    @Override
    double salary() { return super.salary() + 1500 * teamSize; }
}

public class Example1 {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Omkar", 30_000),
            new Engineer("Pallavi", 45_000, 8_000),
            new ChiefEngineer("Raghav", 70_000, 12_000, 6),
        };
        for (Employee e : staff) System.out.println(e.info());
    }
}
