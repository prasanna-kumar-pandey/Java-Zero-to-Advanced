// Day 108 · JDBC: Connecting Java to a Database
// The DAO pattern: hiding the database behind an interface
// Run: java Example3.java        (or: javac Example3.java && java Example3)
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
