// Day 026 · Methods: Defining, Calling and Returning Values
// Breaking a problem into small methods: a report card
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    static int total(int[] marks) {
        int t = 0;
        for (int m : marks) t += m;
        return t;
    }

    static double percentage(int[] marks, int maxPerSubject) {
        return 100.0 * total(marks) / (marks.length * maxPerSubject);
    }

    static boolean passedAll(int[] marks, int passMark) {
        for (int m : marks) if (m < passMark) return false;
        return true;
    }

    static String division(double pct) {
        return pct >= 60 ? "First" : pct >= 45 ? "Second" : pct >= 33 ? "Third" : "None";
    }

    static void printReport(String name, int[] marks) {
        double pct = percentage(marks, 100);
        System.out.printf("%-8s total %3d  %6.2f%%  %-6s  division %s%n", name, total(marks), pct,
                passedAll(marks, 33) ? "PASS" : "FAIL", passedAll(marks, 33) ? division(pct) : "-");
    }

    public static void main(String[] args) {
        printReport("Arjun", new int[] {78, 82, 91, 67, 74});
        printReport("Bela", new int[] {45, 31, 60, 52, 49});
        printReport("Charu", new int[] {55, 48, 42, 61, 50});
    }
}
