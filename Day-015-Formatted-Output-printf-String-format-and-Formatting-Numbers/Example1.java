// Day 015 · Formatted Output: printf, String.format and Formatting Numbers
// printf specifiers, flags, width and precision
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    public static void main(String[] args) {
        int n = 255;
        double x = 31415.926535;
        System.out.printf("[%d] [%8d] [%-8d] [%08d] [%+d]%n", n, n, n, n, n);
        System.out.printf("[%x] [%X] [%o] [%#x]%n", n, n, n, n);
        System.out.printf("[%f] [%.2f] [%12.3f] [%,.2f] [%e]%n", x, x, x, x, x);
        System.out.printf("[%s] [%10s] [%-10s] [%.3s]%n", "Java", "Java", "Java", "Java");
        System.out.printf("[%c] [%b] [%(.1f] [%%]%n", 'J', true, -12.5);
        String s = String.format("%s scored %d/%d", "Meera", 88, 100);
        System.out.println(s + " | " + "%.4f".formatted(Math.E));
    }
}
