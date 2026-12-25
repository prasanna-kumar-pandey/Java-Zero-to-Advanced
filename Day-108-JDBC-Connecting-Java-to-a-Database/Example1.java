// Day 108 · JDBC: Connecting Java to a Database
// Full CRUD with PreparedStatement and a transaction (needs a JDBC driver)
// Run: java Example1.java        (or: javac Example1.java && java Example1)
// NORUN: needs a database driver JAR on the classpath, for example sqlite-jdbc or h2
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Example1 {
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:sqlite:college.db";              // or jdbc:h2:mem:college, jdbc:mysql://localhost:3306/college
        try (Connection con = DriverManager.getConnection(url)) {
            try (Statement st = con.createStatement()) {
                st.executeUpdate("CREATE TABLE IF NOT EXISTS students (roll INTEGER PRIMARY KEY, name TEXT, branch TEXT, cgpa REAL)");
                st.executeUpdate("DELETE FROM students");
            }

            con.setAutoCommit(false);                      // transaction: all or nothing
            try (PreparedStatement ins = con.prepareStatement("INSERT INTO students VALUES (?, ?, ?, ?)")) {
                Object[][] rows = {{101, "Aarohi", "EE", 9.1}, {102, "Bhuvan", "CS", 8.2}, {103, "Chitra", "EE", 8.7}};
                for (Object[] r : rows) {
                    ins.setInt(1, (Integer) r[0]);
                    ins.setString(2, (String) r[1]);
                    ins.setString(3, (String) r[2]);
                    ins.setDouble(4, (Double) r[3]);
                    ins.addBatch();
                }
                ins.executeBatch();
                con.commit();
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }

            try (PreparedStatement upd = con.prepareStatement("UPDATE students SET cgpa = cgpa + ? WHERE branch = ?")) {
                upd.setDouble(1, 0.1);
                upd.setString(2, "EE");
                System.out.println("rows updated: " + upd.executeUpdate());
            }
            con.commit();

            try (PreparedStatement q = con.prepareStatement("SELECT roll, name, cgpa FROM students WHERE cgpa >= ? ORDER BY cgpa DESC")) {
                q.setDouble(1, 8.5);
                try (ResultSet rs = q.executeQuery()) {
                    while (rs.next()) System.out.printf("%d %-8s %.2f%n", rs.getInt("roll"), rs.getString("name"), rs.getDouble("cgpa"));
                }
            }
        }
    }
}
