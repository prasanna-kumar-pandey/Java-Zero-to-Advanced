// Day 049 · Inheritance and super
// super.field, hidden fields and the implicit super() call
// Run: java Example3.java        (or: javac Example3.java && java Example3)
class Device {
    protected String name = "generic device";
    Device() { System.out.println("Device() runs first (inserted super() call)"); }
    void start() { System.out.println("Device.start: self-test"); }
}

class Inverter extends Device {
    protected String name = "solar inverter";        // hides the parent's field (avoid this in real code)

    @Override
    void start() {
        super.start();                               // reuse the parent's behaviour
        System.out.println("Inverter.start: syncing with grid");
    }

    void names() { System.out.println("this.name = " + this.name + ", super.name = " + super.name); }
}

public class Example3 {
    public static void main(String[] args) {
        Inverter inv = new Inverter();
        inv.start();
        inv.names();
        Device d = inv;
        System.out.println("field through a Device reference: " + d.name + " (fields are not polymorphic)");
    }
}
