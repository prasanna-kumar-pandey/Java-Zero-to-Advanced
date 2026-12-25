// Day 029 · Recursion
// StackOverflowError and the call depth
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    static int depth = 0;

    static void dive() {
        depth++;
        dive();                         // no base case!
    }

    static int countDown(int n) { return n == 0 ? 0 : 1 + countDown(n - 1); }

    public static void main(String[] args) {
        System.out.println("countDown(5000) = " + countDown(5000));
        try {
            dive();
        } catch (StackOverflowError e) {
            System.out.println("StackOverflowError after about " + (depth / 1000) * 1000 + " calls");
        }
    }
}
