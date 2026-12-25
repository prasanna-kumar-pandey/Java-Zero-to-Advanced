// Day 071 · Set: HashSet, LinkedHashSet and TreeSet
// TreeSet navigation: nearest standard ratings
// Run: java Example3.java        (or: javac Example3.java && java Example3)
import java.util.TreeSet;

public class Example3 {
    public static void main(String[] args) {
        TreeSet<Integer> mcbRatings = new TreeSet<>(java.util.List.of(6, 10, 16, 20, 25, 32, 40, 50, 63));
        int[] loads = {7, 18, 32, 45, 70};
        for (int load : loads) {
            Integer pick = mcbRatings.ceiling(load);                 // smallest rating >= load
            System.out.println("load " + load + " A -> MCB " + (pick == null ? "none (use MCCB)" : pick + " A") + ", next lower " + mcbRatings.lower(load));
        }
        System.out.println("first " + mcbRatings.first() + ", last " + mcbRatings.last());
        System.out.println("headSet(<20) " + mcbRatings.headSet(20) + ", tailSet(>=40) " + mcbRatings.tailSet(40));
        System.out.println("subSet[10,32) " + mcbRatings.subSet(10, 32) + ", descending " + mcbRatings.descendingSet());
    }
}
