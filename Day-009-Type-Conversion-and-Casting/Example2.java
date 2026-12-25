// Day 009 · Type Conversion and Casting
// Numeric promotion and compound assignment
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    public static void main(String[] args) {
        byte a = 10, b = 20;
        // byte c = a + b;           compile error: possible lossy conversion from int to byte
        byte c = (byte) (a + b);
        System.out.println("c = " + c);

        short s = 1000;
        s += 5;                       // compiles: compound assignment includes a cast
        System.out.println("s = " + s);

        int total = 437, subjects = 5;
        System.out.println("int / int      = " + total / subjects);
        System.out.println("cast first     = " + (double) total / subjects);
        System.out.println("cast too late  = " + (double) (total / subjects));

        char ch = 'a';
        ch += 2;                      // still a char
        System.out.println("'a' + 2 = " + ch + ", but 'a' + 2 in an expression = " + ('a' + 2));
    }
}
