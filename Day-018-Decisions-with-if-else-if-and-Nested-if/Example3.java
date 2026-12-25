// Day 018 · Decisions with if, else-if and Nested if
// Comparing Strings safely in conditions
// Run: java Example3.java        (or: javac Example3.java && java Example3)
public class Example3 {
    static String access(String role) {
        if ("admin".equals(role)) return "full access";              // constant first: safe for null
        else if ("faculty".equalsIgnoreCase(role)) return "can edit marks";
        else if (role != null && role.startsWith("stud")) return "can view marks";
        else return "no access";
    }

    public static void main(String[] args) {
        String[] roles = {"admin", "FACULTY", "student", "guest", null};
        for (String r : roles) System.out.println(r + " -> " + access(r));
    }
}
