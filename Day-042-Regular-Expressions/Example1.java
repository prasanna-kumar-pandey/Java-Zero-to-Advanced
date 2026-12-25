// Day 042 · Regular Expressions
// Validating input with matches
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    public static void main(String[] args) {
        String mobile = "[6-9]\\d{9}";
        String pincode = "[1-9]\\d{5}";
        String email = "[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+";
        String vehicle = "[A-Z]{2}\\s?\\d{2}\\s?[A-Z]{1,2}\\s?\\d{4}";
        String strong = "(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[^\\w\\s]).{8,}";    // look-aheads

        String[][] tests = {
            {"mobile", mobile, "9876543210"}, {"mobile", mobile, "1234567890"},
            {"pincode", pincode, "136119"}, {"pincode", pincode, "036119"},
            {"email", email, "student.ee@nitkkr.ac.in"}, {"email", email, "bad@com"},
            {"vehicle", vehicle, "HR 07 AB 1234"}, {"vehicle", vehicle, "HR07X12"},
            {"password", strong, "Grid@2026"}, {"password", strong, "grid2026"},
        };
        for (String[] t : tests) System.out.printf("%-9s %-26s %s%n", t[0], t[2], t[2].matches(t[1]) ? "valid" : "INVALID");
    }
}
