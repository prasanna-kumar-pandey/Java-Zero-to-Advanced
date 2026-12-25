// Day 037 · Strings: Creation, Immutability and the String Pool
// Immutability: methods return new strings
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    public static void main(String[] args) {
        String s = "power system";
        s.toUpperCase();
        s.replace("power", "control");
        System.out.println("after calls without assignment: " + s);

        String upper = s.toUpperCase();
        String replaced = s.replace("power", "control");
        System.out.println("upper    : " + upper);
        System.out.println("replaced : " + replaced);
        System.out.println("original : " + s);

        String t = s;
        s = s + " analysis";                        // s now refers to a new object
        System.out.println("t = " + t + " | s = " + s);
    }
}
