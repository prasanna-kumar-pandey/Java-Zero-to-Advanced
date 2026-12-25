// Day 026 · Methods: Defining, Calling and Returning Values
// Static methods with different signatures
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    static void printLine(int width) {
        System.out.println("=".repeat(width));
    }

    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int d = 2; (long) d * d <= n; d++)
            if (n % d == 0) return false;
        return true;
    }

    static double celsiusToFahrenheit(double c) {
        return c * 9 / 5 + 32;
    }

    static String initials(String fullName) {
        StringBuilder sb = new StringBuilder();
        for (String part : fullName.trim().split("\\s+")) sb.append(Character.toUpperCase(part.charAt(0)));
        return sb.toString();
    }

    public static void main(String[] args) {
        printLine(30);
        System.out.println("isPrime(97) = " + isPrime(97) + ", isPrime(91) = " + isPrime(91));
        System.out.println("37 C = " + celsiusToFahrenheit(37) + " F");
        System.out.println("initials = " + initials("prasanna kumar pandey"));
        printLine(30);
    }
}
