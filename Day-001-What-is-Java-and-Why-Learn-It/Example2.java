// Day 001 · What is Java and Why Learn It
// Java tells you about the machine it runs on
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    public static void main(String[] args) {
        System.out.println("Java version  : " + System.getProperty("java.version"));
        System.out.println("Java vendor   : " + System.getProperty("java.vendor"));
        System.out.println("OS name       : " + System.getProperty("os.name"));
        System.out.println("CPU cores     : " + Runtime.getRuntime().availableProcessors());
        System.out.println("Max memory    : " + Runtime.getRuntime().maxMemory() / (1024 * 1024) + " MB");
    }
}
