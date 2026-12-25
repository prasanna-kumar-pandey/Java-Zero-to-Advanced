// Day 103 · Reflection: Inspecting and Using Classes at Run Time
// Inspecting a class: fields, methods and constructors
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

class Transformer implements Comparable<Transformer> {
    public static final String STANDARD = "IS 1180";
    private final String id;
    protected double ratingKva;
    private double loadKva;

    public Transformer(String id, double ratingKva) { this.id = id; this.ratingKva = ratingKva; }
    private Transformer() { this("unnamed", 100); }

    public double loadPercent() { return 100 * loadKva / ratingKva; }
    public void addLoad(double kva) { loadKva += kva; }
    private void secretCalibration() { loadKva *= 0.98; }
    public int compareTo(Transformer o) { return Double.compare(ratingKva, o.ratingKva); }
}

public class Example1 {
    public static void main(String[] args) {
        Class<?> c = Transformer.class;
        System.out.println("class " + c.getSimpleName() + " extends " + c.getSuperclass().getSimpleName()
                + " implements " + Arrays.stream(c.getInterfaces()).map(Class::getSimpleName).toList());
        System.out.println("fields:");
        for (Field f : c.getDeclaredFields()) System.out.println("  " + Modifier.toString(f.getModifiers()) + " " + f.getType().getSimpleName() + " " + f.getName());
        System.out.println("methods:");
        Arrays.stream(c.getDeclaredMethods()).filter(m -> !m.isBridge()).map(m -> "  " + Modifier.toString(m.getModifiers()) + " " + m.getReturnType().getSimpleName() + " " + m.getName() + "(" + m.getParameterCount() + " params)")
              .sorted().distinct().forEach(System.out::println);
        System.out.println("constructors:");
        for (Constructor<?> k : c.getDeclaredConstructors()) System.out.println("  " + Modifier.toString(k.getModifiers()) + " " + Arrays.stream(k.getParameterTypes()).map(Class::getSimpleName).toList());
        Method[] publicMethods = c.getMethods();
        System.out.println("public methods including inherited from Object: " + publicMethods.length + " (the compiler also adds a hidden bridge method for compareTo(Object))");
    }
}
