// Day 009 · Type Conversion and Casting
// Converting between Strings and numbers safely
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    static Integer tryParse(String text) {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static void main(String[] args) {
        String[] inputs = {"230", " 45 ", "12abc", "", "2147483648"};
        for (String in : inputs) {
            Integer v = tryParse(in);
            System.out.printf("%-14s -> %s%n", "\"" + in + "\"", v == null ? "invalid" : v.toString());
        }
        double d = Double.parseDouble("3.3e3");
        boolean b = Boolean.parseBoolean("TRUE");
        String s = String.valueOf(42) + Integer.toString(7) + 3.5;
        System.out.println(d + " " + b + " " + s);
    }
}
