// Day 043 · Text Blocks, Formatting and Useful String Utilities
// Format specifiers in one place
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    public static void main(String[] args) {
        System.out.println(String.format("[%10s] [%-10s] [%.3s]", "right", "left", "truncate"));
        System.out.println(String.format("[%5d] [%-5d] [%05d] [%,d] [%+d]", 42, 42, 42, 12345678, 42));
        System.out.println(String.format("[%.2f] [%10.3f] [%e] [%.2e]", Math.PI, Math.E, 6.02214076e23, 0.000123));
        System.out.println(String.format("[%x] [%X] [%o] [%08X]", 255, 255, 8, 48879));
        System.out.println(String.format("[%b] [%c] [%%] [%s]", true, 'J', java.time.LocalDate.of(2026, 11, 26)));
        System.out.println(String.format("%2$s before %1$s", "first", "second"));
    }
}
