// Day 007 · Primitive Data Types
// char is a Unicode number; boolean is not a number
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    public static void main(String[] args) {
        char c = 'A';
        System.out.println(c + " has code " + (int) c);
        System.out.println("next letter: " + (char) (c + 1));
        char hindi = 'क';
        System.out.println(hindi + " has code " + (int) hindi + " (Unicode, not ASCII)");

        char digit = '7';
        int value = digit - '0';
        System.out.println("'" + digit + "' as a number: " + value + ", Character.getNumericValue: " + Character.getNumericValue(digit));

        boolean passed = 72 >= 40;
        System.out.println("passed = " + passed);
        // if (1) { }   compile error: int cannot be converted to boolean
    }
}
