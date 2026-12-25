// Day 003 · Your First Program: Structure of a Java Program
// print, println, printf and escape sequences
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    public static void main(String[] args) {
        System.out.print("No newline after this. ");
        System.out.println("println adds one.");
        System.out.printf("%s scored %d marks (%.1f%%)%n", "Asha", 437, 87.4);

        System.out.println("Name\tBranch\tYear");
        System.out.println("Ravi\tEE\t2");
        System.out.println("He said \"Java\" and used a backslash \\");
        System.out.println("Unicode: अ आ ₹ Ω");   // Hindi letters, rupee sign, Omega
    }
}
