// Day 014 · Keyboard Input: Scanner and BufferedReader
// Reading different types with Scanner
// Run: java Example1.java        (or: javac Example1.java && java Example1)
// Input: Prasanna
// Input: 24 8.7 true
// Input: NIT Kurukshetra, Haryana
import java.util.Scanner;

public class Example1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("First name: ");
        String name = in.next();
        System.out.print("Age, CGPA, hosteller (true/false): ");
        int age = in.nextInt();
        double cgpa = in.nextDouble();
        boolean hosteller = in.nextBoolean();
        in.nextLine();                               // consume the leftover newline!
        System.out.print("College: ");
        String college = in.nextLine();

        System.out.println();
        System.out.printf("%s, %d years, CGPA %.2f, hosteller: %b%nCollege: %s%n", name, age, cgpa, hosteller, college);
    }
}
