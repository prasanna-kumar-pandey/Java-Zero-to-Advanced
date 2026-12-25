# Day 108 · JDBC: Connecting Java to a Database

_Advanced Java_

## JDBC = Java Database Connectivity
A standard API (`java.sql`) plus a **driver** JAR per database (MySQL Connector/J, PostgreSQL, SQLite, H2…).
```java
try (Connection con = DriverManager.getConnection(url, user, password);
     PreparedStatement ps = con.prepareStatement("SELECT * FROM students WHERE cgpa > ?")) {
    ps.setDouble(1, 8.5);
    try (ResultSet rs = ps.executeQuery()) {
        while (rs.next()) System.out.println(rs.getString("name") + " " + rs.getDouble("cgpa"));
    }
}
```
| Interface | Role |
|-----------|------|
| `Connection` | session; transactions (`setAutoCommit(false)`, `commit`, `rollback`) |
| `Statement` | plain SQL (avoid with user input) |
| `PreparedStatement` | precompiled SQL with `?` parameters — **prevents SQL injection** |
| `CallableStatement` | stored procedures |
| `ResultSet` | rows: `next()`, `getInt`, `getString`… |

`executeQuery` (SELECT) → ResultSet; `executeUpdate` (INSERT/UPDATE/DELETE) → row count; batches with `addBatch`/`executeBatch`.

URLs: `jdbc:mysql://localhost:3306/college`, `jdbc:postgresql://localhost/college`, `jdbc:sqlite:college.db`, `jdbc:h2:mem:test`.

Real apps add a **connection pool** (HikariCP) and often an ORM (**JPA/Hibernate**, Spring Data). To run example 1, put a driver JAR on the classpath: `java -cp .:sqlite-jdbc.jar Example1.java`.

## Examples

### Example 1: Full CRUD with PreparedStatement and a transaction (needs a JDBC driver)  ([`Example1.java`](Example1.java))

```java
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
```

### Example 2: SQL injection: why string concatenation is dangerous  ([`Example2.java`](Example2.java))

```java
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
```

### Example 3: The DAO pattern: hiding the database behind an interface  ([`Example3.java`](Example3.java))

```java
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;

record Student(int roll, String name, String branch, double cgpa) { }

interface StudentDao {                                  // the rest of the app only knows this
    void save(Student s);
    Optional<Student> findByRoll(int roll);
    List<Student> findByBranch(String branch);
    boolean delete(int roll);
}

class InMemoryStudentDao implements StudentDao {        // a JdbcStudentDao would run SQL instead
    private final Map<Integer, Student> table = new TreeMap<>();
    public void save(Student s) { table.put(s.roll(), s); }
    public Optional<Student> findByRoll(int roll) { return Optional.ofNullable(table.get(roll)); }
    public List<Student> findByBranch(String b) {
        List<Student> out = new ArrayList<>();
        for (Student s : table.values()) if (s.branch().equals(b)) out.add(s);
        return out;
    }
    public boolean delete(int roll) { return table.remove(roll) != null; }
}

public class Example3 {
    public static void main(String[] args) {
        StudentDao dao = new InMemoryStudentDao();
        dao.save(new Student(101, "Aarohi", "EE", 9.1));
        dao.save(new Student(102, "Bhuvan", "CS", 8.2));
        dao.save(new Student(103, "Chitra", "EE", 8.7));
        System.out.println("roll 102: " + dao.findByRoll(102).map(Student::name).orElse("-"));
        System.out.println("EE students: " + dao.findByBranch("EE"));
        System.out.println("delete 101: " + dao.delete(101) + ", again: " + dao.delete(101));
        System.out.println("JDBC version: same interface, methods run PreparedStatements; tests can keep using the in-memory one");
    }
}
```

## Practice

1. Install SQLite or H2, add the driver JAR and run example 1.
2. Write a `JdbcStudentDao` that implements the DAO interface with PreparedStatements.
3. Add a transaction that transfers marks between two rows and rolls back on error.
4. Explain SQL injection to a friend with one example.

---

[⬅ Day 107](../Day-107-HTTP-A-REST-Server-with-HttpServer-and-Calls-with-HttpClient/README.md) · [🏠 Home](../README.md) · [Day 109 ➡](../Day-109-Design-Patterns-I-Creational-Patterns/README.md)
