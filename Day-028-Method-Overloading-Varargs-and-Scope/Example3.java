// Day 028 · Method Overloading, Varargs and Scope
// Shadowing: local variables, parameters and fields
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    static int count = 100;                 // a field
    private final String name;

    Example3(String name) {
        this.name = name;                   // the parameter shadows the field: this.name reaches the field
    }

    static void demo() {
        int count = 5;                      // local variable shadows the static field
        System.out.println("local count = " + count + ", field count = " + Example3.count);
    }

    public static void main(String[] args) {
        demo();
        Example3 m = new Example3("meter-7");
        System.out.println("name field = " + m.name);
        for (int i = 0; i < 2; i++) {
            int square = i * i;
            System.out.println("i = " + i + ", square = " + square);
        }
    }
}
