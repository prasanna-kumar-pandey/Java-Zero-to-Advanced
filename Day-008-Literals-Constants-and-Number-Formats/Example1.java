// Day 008 · Literals, Constants and Number Formats
// Integer literals in different bases
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    public static void main(String[] args) {
        int dec = 255, bin = 0b1111_1111, oct = 0377, hex = 0xFF;
        System.out.println(dec + " " + bin + " " + oct + " " + hex + " (all the same number)");
        System.out.println("careful: 010 = " + 010);

        long population = 1_428_627_663L;
        System.out.println("India's population (approx.): " + population);

        System.out.println("255 in binary " + Integer.toBinaryString(255) + ", hex " + Integer.toHexString(255)
                + ", octal " + Integer.toOctalString(255) + ", base 36 " + Integer.toString(255, 36));
        System.out.println("parse \"1011\" base 2 = " + Integer.parseInt("1011", 2) + ", \"ff\" base 16 = " + Integer.parseInt("ff", 16));
        System.out.println("2.5e3 = " + 2.5e3 + ", 1e-6 = " + 1e-6 + ", 3.0f = " + 3.0f);
    }
}
