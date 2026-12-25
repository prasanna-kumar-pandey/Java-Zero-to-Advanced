// Day 002 · JDK, JRE and JVM: Installing Java and an IDE
// Things you would normally try in JShell
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    public static void main(String[] args) {
        // Each line below could be typed directly into jshell without the class around it
        System.out.println(2 + 3 * 4);
        System.out.println(Math.sqrt(2));
        System.out.println("NIT".repeat(3));
        System.out.println(Integer.MAX_VALUE);
        System.out.println(java.time.LocalDate.of(2025, 11, 26).getDayOfWeek());
    }
}
