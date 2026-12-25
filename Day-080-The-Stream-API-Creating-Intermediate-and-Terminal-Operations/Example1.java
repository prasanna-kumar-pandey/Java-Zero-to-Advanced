// Day 080 · The Stream API: Creating, Intermediate and Terminal Operations
// Filter, map, sorted, limit and terminal operations
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.List;

record Order(String id, String city, double amount, boolean paid) { }

public class Example1 {
    public static void main(String[] args) {
        List<Order> orders = List.of(
            new Order("O1", "Delhi", 2450, true), new Order("O2", "Pune", 890, false),
            new Order("O3", "Delhi", 15_200, true), new Order("O4", "Jaipur", 4300, true),
            new Order("O5", "Pune", 7600, true), new Order("O6", "Kochi", 320, false));

        List<String> bigPaid = orders.stream()
            .filter(Order::paid)
            .filter(o -> o.amount() > 2000)
            .sorted((a, b) -> Double.compare(b.amount(), a.amount()))
            .map(o -> o.id() + "@" + o.city())
            .limit(3)
            .toList();
        System.out.println("top paid orders > 2000: " + bigPaid);

        System.out.println("count unpaid       : " + orders.stream().filter(o -> !o.paid()).count());
        System.out.println("total revenue      : " + orders.stream().filter(Order::paid).mapToDouble(Order::amount).sum());
        System.out.println("distinct cities    : " + orders.stream().map(Order::city).distinct().sorted().toList());
        System.out.println("any order > 10000? : " + orders.stream().anyMatch(o -> o.amount() > 10_000));
        System.out.println("all above 100?     : " + orders.stream().allMatch(o -> o.amount() > 100));
        System.out.println("first Pune order   : " + orders.stream().filter(o -> o.city().equals("Pune")).findFirst().map(Order::id).orElse("none"));
        System.out.println("smallest order     : " + orders.stream().min((a, b) -> Double.compare(a.amount(), b.amount())).orElseThrow());
    }
}
