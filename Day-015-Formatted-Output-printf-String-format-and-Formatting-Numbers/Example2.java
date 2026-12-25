// Day 015 · Formatted Output: printf, String.format and Formatting Numbers
// A neatly formatted marks table
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    public static void main(String[] args) {
        String[] names = {"Aditya", "Bhumi", "Chetan", "Deepa"};
        int[][] marks = {{78, 85, 92}, {91, 88, 95}, {55, 62, 48}, {82, 79, 88}};
        System.out.printf("%-8s %6s %8s %9s %8s%n", "Name", "Maths", "Physics", "Circuits", "Percent");
        System.out.println("-".repeat(43));
        for (int i = 0; i < names.length; i++) {
            int total = marks[i][0] + marks[i][1] + marks[i][2];
            System.out.printf("%-8s %6d %8d %9d %7.2f%%%n", names[i], marks[i][0], marks[i][1], marks[i][2], total / 3.0);
        }
    }
}
