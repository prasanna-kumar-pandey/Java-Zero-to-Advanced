// Day 011 · Relational, Logical and Conditional Operators
// Logical operators and short-circuit evaluation
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    static boolean check(String name, boolean result) {
        System.out.println("    evaluating " + name);
        return result;
    }

    public static void main(String[] args) {
        System.out.println("false && B:");
        if (check("A", false) && check("B", true)) { System.out.println("    yes"); }
        System.out.println("false & B (non-short-circuit):");
        if (check("A", false) & check("B", true)) { System.out.println("    yes"); }

        String name = null;
        if (name != null && name.length() > 3)          // safe: length() never called on null
            System.out.println("long name");
        else
            System.out.println("name is null or short");

        int attendance = 82;
        double cgpa = 8.1;
        boolean backlog = false;
        boolean eligible = attendance >= 75 && cgpa >= 7.0 && !backlog;
        System.out.println("placement eligible: " + eligible + ", XOR example: " + (true ^ false));
    }
}
