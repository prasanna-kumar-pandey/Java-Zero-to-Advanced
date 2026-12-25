// Day 046 · static Members, Static and Instance Initializer Blocks
// The order of static blocks, instance blocks and constructors
// Run: java Example2.java        (or: javac Example2.java && java Example2)
class Parent {
    static { System.out.println("1. Parent static block"); }
    { System.out.println("3. Parent instance block"); }
    Parent() { System.out.println("4. Parent constructor"); }
}

class Child extends Parent {
    static { System.out.println("2. Child static block"); }
    private final String tag = log("5. Child field initializer");
    { System.out.println("6. Child instance block"); }
    Child() { System.out.println("7. Child constructor (tag=" + tag + ")"); }

    static String log(String msg) { System.out.println(msg); return "ok"; }
}

public class Example2 {
    public static void main(String[] args) {
        System.out.println("--- first object ---");
        new Child();
        System.out.println("--- second object (static blocks do not run again) ---");
        new Child();
    }
}
