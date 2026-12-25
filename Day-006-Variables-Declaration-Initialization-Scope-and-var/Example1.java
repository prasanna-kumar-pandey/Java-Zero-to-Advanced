// Day 006 · Variables: Declaration, Initialization, Scope and var
// Local, instance and static variables
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    static int objectsCreated = 0;      // static: one copy shared by all objects
    String name;                        // instance: one copy per object
    int units;                          // instance fields get default value 0

    Example1(String name) {
        this.name = name;
        objectsCreated++;
    }

    public static void main(String[] args) {
        int localCount = 3;             // local: must be initialized before use
        Example1 m1 = new Example1("Meter-A");
        Example1 m2 = new Example1("Meter-B");
        m1.units = 120;

        System.out.println(m1.name + " units = " + m1.units);
        System.out.println(m2.name + " units = " + m2.units + " (default value)");
        System.out.println("objects created = " + objectsCreated);
        System.out.println("local count = " + localCount);
        // int y; System.out.println(y);   compile error: variable y might not have been initialized
    }
}
