// Day 063 · Exceptions: try, catch, finally and the Hierarchy
// Catching common runtime exceptions
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    public static void main(String[] args) {
        String[] inputs = {"42", "abc", "0", "-5", null};
        int[] slots = new int[3];
        for (String in : inputs) {
            try {
                int n = Integer.parseInt(in);          // may throw NumberFormatException
                int r = 100 / n;                        // may throw ArithmeticException
                slots[n] = r;                           // may throw ArrayIndexOutOfBoundsException
                System.out.println(in + " -> stored " + r);
            } catch (NumberFormatException e) {
                System.out.println(in + " -> not a number: " + e.getMessage());
            } catch (ArithmeticException e) {
                System.out.println(in + " -> arithmetic problem: " + e.getMessage());
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println(in + " -> bad index: " + e.getMessage());
            }
        }
        System.out.println("program continues normally");
    }
}
