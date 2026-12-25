// Day 004 · How Java Runs: Bytecode, the JVM and the JIT Compiler
// Which class loader loaded a class?
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    public static void main(String[] args) {
        System.out.println("Example3 loaded by   : " + Example3.class.getClassLoader().getName());
        System.out.println("String loaded by : " + String.class.getClassLoader() + " (null = bootstrap loader)");
        System.out.println("java.sql.Date by : " + java.sql.Date.class.getClassLoader().getName());
        System.out.println("Class file version for this JVM: " + System.getProperty("java.class.version"));
    }
}
