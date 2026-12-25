// Day 063 · Exceptions: try, catch, finally and the Hierarchy
// The call stack, the stack trace and an uncaught exception
// Run: java Example3.java        (or: javac Example3.java && java Example3)
// Exit: 1
public class Example3 {
    static double average(int[] marks) {
        return (double) sum(marks) / marks.length;
    }

    static int sum(int[] marks) {
        int s = 0;
        for (int m : marks) s += m;
        return s;
    }

    public static void main(String[] args) {
        System.out.println("average = " + average(new int[] {70, 80, 90}));
        try {
            average(null);
        } catch (NullPointerException e) {
            System.out.println("caught: " + e.getClass().getSimpleName());
            for (StackTraceElement el : e.getStackTrace()) System.out.println("   at " + el.getMethodName() + " line " + el.getLineNumber());
        }
        System.out.println("now an UNCAUGHT exception ends the program with exit code 1:");
        System.out.println(average(new int[0]) > 0 ? "" : "NaN is not an exception: " + average(new int[0]));
        Object o = "text";
        Integer i = (Integer) o;                     // ClassCastException, not caught
        System.out.println(i);
    }
}
