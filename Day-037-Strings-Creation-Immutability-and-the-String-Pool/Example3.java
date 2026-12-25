// Day 037 · Strings: Creation, Immutability and the String Pool
// String concatenation in a loop vs StringBuilder
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    public static void main(String[] args) {
        int n = 30_000;
        long t0 = System.nanoTime();
        String s = "";
        for (int i = 0; i < n; i++) s += i % 10;          // creates a new String every time
        long t1 = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) sb.append(i % 10);    // grows one buffer
        String s2 = sb.toString();
        long t2 = System.nanoTime();
        System.out.println("same result: " + s.equals(s2) + ", length " + s2.length());
        System.out.println("StringBuilder was faster: " + ((t2 - t1) < (t1 - t0)));
    }
}
