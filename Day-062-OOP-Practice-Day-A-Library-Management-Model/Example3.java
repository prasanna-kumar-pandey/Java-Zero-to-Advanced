// Day 062 · OOP Practice Day: A Library Management Model
// A text report built from objects with StringBuilder
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.List;

record Copy(String title, String category, int copies, int issued) {
    int available() { return copies - issued; }
    double usage() { return 100.0 * issued / copies; }
}

public class Example3 {
    public static void main(String[] args) {
        List<Copy> stock = List.of(
            new Copy("Control Systems", "EE", 12, 11),
            new Copy("Data Structures", "CS", 20, 9),
            new Copy("Engineering Maths", "Common", 30, 27),
            new Copy("Power Electronics", "EE", 8, 2));
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-20s %-7s %6s %6s %6s%n", "Title", "Dept", "Copies", "Free", "Use%"));
        int totalCopies = 0, totalIssued = 0;
        for (Copy c : stock) {
            sb.append(String.format("%-20s %-7s %6d %6d %5.0f%%%s%n", c.title(), c.category(), c.copies(), c.available(), c.usage(), c.usage() > 85 ? "  <- buy more" : ""));
            totalCopies += c.copies();
            totalIssued += c.issued();
        }
        sb.append(String.format("%-28s %6d %6d %5.0f%%%n", "TOTAL", totalCopies, totalCopies - totalIssued, 100.0 * totalIssued / totalCopies));
        System.out.print(sb);
    }
}
