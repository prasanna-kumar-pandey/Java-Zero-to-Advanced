// Day 002 · JDK, JRE and JVM: Installing Java and an IDE
// Check that your installation works
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    public static void main(String[] args) {
        System.out.println("JDK works!");
        System.out.println("java.home      = " + System.getProperty("java.home"));
        System.out.println("Runtime version= " + Runtime.version());
        System.out.println("Feature release= " + Runtime.version().feature());
        System.out.println("user.dir       = (the folder you ran the program from)");
    }
}
