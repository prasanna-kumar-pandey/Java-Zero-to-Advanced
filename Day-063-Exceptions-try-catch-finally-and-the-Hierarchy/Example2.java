// Day 063 · Exceptions: try, catch, finally and the Hierarchy
// finally always runs, even after return
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    static int test(int mode) {
        try {
            System.out.println("  try block, mode " + mode);
            if (mode == 1) return 10;
            if (mode == 2) throw new IllegalStateException("boom");
            return 20;
        } catch (IllegalStateException e) {
            System.out.println("  caught " + e.getMessage());
            return 30;
        } finally {
            System.out.println("  finally runs (cleanup)");
        }
    }

    public static void main(String[] args) {
        for (int m = 0; m <= 2; m++) System.out.println("returned " + test(m));
    }
}
