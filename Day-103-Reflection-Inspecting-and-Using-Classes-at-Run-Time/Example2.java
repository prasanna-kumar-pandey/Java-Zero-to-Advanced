// Day 103 · Reflection: Inspecting and Using Classes at Run Time
// Creating objects, calling methods and changing private fields
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

class Motor {
    private final String model;
    private int speedRpm;
    Motor(String model) { this.model = model; }
    private void start(int rpm) { speedRpm = rpm; }
    public String status() { return model + " at " + speedRpm + " rpm"; }
}

public class Example2 {
    public static void main(String[] args) throws Exception {
        Class<?> c = Class.forName("Motor");                                  // load by name
        Constructor<?> ctor = c.getDeclaredConstructor(String.class);
        Object m = ctor.newInstance("IE3-7.5kW");

        Method start = c.getDeclaredMethod("start", int.class);
        start.setAccessible(true);                                            // break into a private method
        start.invoke(m, 1450);
        System.out.println(c.getMethod("status").invoke(m));

        Field speed = c.getDeclaredField("speedRpm");
        speed.setAccessible(true);
        speed.setInt(m, 2900);
        System.out.println("after changing a private field: " + ((Motor) m).status());

        try {
            c.getMethod("start", int.class);                                  // getMethod only finds public methods
        } catch (NoSuchMethodException e) {
            System.out.println("getMethod cannot see private start(): " + e.getMessage());
        }
    }
}
