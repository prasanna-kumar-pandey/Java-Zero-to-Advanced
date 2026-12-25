// Day 104 · JVM Internals: Class Loading, Memory Areas and Garbage Collection
// Class loaders and when classes are loaded
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    static class Lazy {
        static { System.out.println("  Lazy class initialised now (first real use)"); }
        static int value() { return 42; }
    }

    public static void main(String[] args) throws Exception {
        System.out.println("String loaded by: " + String.class.getClassLoader() + " (null = bootstrap loader)");
        System.out.println("java.sql.Date loaded by: " + java.sql.Date.class.getClassLoader().getName());
        System.out.println("this class loaded by: " + Example1.class.getClassLoader().getName());
        System.out.println("its parent: " + Example1.class.getClassLoader().getParent().getName());

        System.out.println("declaring a variable of type Lazy...");
        Lazy unused = null;
        System.out.println("variable declared (" + unused + "), class not initialised yet");
        System.out.println("calling Lazy.value() = " + Lazy.value());
        Class<?> c = Class.forName("java.util.concurrent.ConcurrentHashMap");
        System.out.println("Class.forName loaded " + c.getSimpleName() + " from module " + c.getModule().getName());
    }
}
