// Day 108 · JDBC: Connecting Java to a Database
// SQL injection: why string concatenation is dangerous
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.sql.DriverManager;
import java.sql.SQLException;

public class Example2 {
    static String unsafeQuery(String user, String pass) {
        return "SELECT * FROM users WHERE name = '" + user + "' AND password = '" + pass + "'";
    }

    public static void main(String[] args) {
        System.out.println("normal login : " + unsafeQuery("prasanna", "secret"));
        System.out.println("attack       : " + unsafeQuery("admin' --", "anything"));
        System.out.println("  -> everything after -- is a comment: the password check disappears!");
        System.out.println("attack 2     : " + unsafeQuery("x", "' OR '1'='1"));
        System.out.println("  -> the WHERE clause is always true");
        System.out.println("PreparedStatement sends the values separately, so they can never change the SQL.");

        try {
            DriverManager.getConnection("jdbc:sqlite:test.db");
        } catch (SQLException e) {
            System.out.println("without a driver JAR: " + e.getMessage());
        }
    }
}
