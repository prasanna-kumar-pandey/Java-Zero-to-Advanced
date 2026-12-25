// Day 005 · Building Blocks: Tokens, Keywords, Identifiers, Comments and Naming Conventions
// Valid and invalid identifiers
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    public static void main(String[] args) {
        int marks = 90;
        int Marks = 75;             // different from marks
        int _count = 1;
        int $price = 499;
        int student2 = 2;
        int totalMarks = marks + Marks;
        // int 2student = 2;        invalid: starts with a digit
        // int class = 5;           invalid: keyword
        // int total-marks = 5;     invalid: '-' is an operator
        int var = 10;               // allowed: var is only a contextual keyword
        System.out.println(marks + " " + Marks + " " + _count + " " + $price + " " + student2 + " " + totalMarks + " " + var);
    }
}
