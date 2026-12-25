// Day 045 · Constructors, this and Constructor Chaining
// The default constructor disappears once you write one
// Run: java Example3.java        (or: javac Example3.java && java Example3)
class Sensor {
    String tag;
    double value;
    // no constructor written -> Java provides Sensor() { }
}

class Meter {
    String id;

    Meter(String id) { this.id = id; }
    // now there is NO Meter() constructor; new Meter() would not compile
}

public class Example3 {
    public static void main(String[] args) {
        Sensor s = new Sensor();
        s.tag = "TEMP-1";
        System.out.println("sensor " + s.tag + " value " + s.value);
        Meter m = new Meter("EM-1001");
        System.out.println("meter " + m.id);
        // Meter bad = new Meter();   // error: constructor Meter in class Meter cannot be applied to given types
    }
}
