// Day 071 · Set: HashSet, LinkedHashSet and TreeSet
// Set algebra: common and unique subjects
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.Set;
import java.util.TreeSet;

public class Example2 {
    public static void main(String[] args) {
        Set<String> ee = Set.of("Maths", "Circuits", "Machines", "Power Systems", "Java");
        Set<String> cs = Set.of("Maths", "Data Structures", "Java", "DBMS", "Networks");

        Set<String> union = new TreeSet<>(ee);
        union.addAll(cs);
        Set<String> common = new TreeSet<>(ee);
        common.retainAll(cs);
        Set<String> onlyEe = new TreeSet<>(ee);
        onlyEe.removeAll(cs);
        Set<String> symmetric = new TreeSet<>(union);
        symmetric.removeAll(common);

        System.out.println("union     : " + union);
        System.out.println("common    : " + common);
        System.out.println("only EE   : " + onlyEe);
        System.out.println("symmetric : " + symmetric);
        System.out.println("common is a subset of EE? " + ee.containsAll(common));
    }
}
