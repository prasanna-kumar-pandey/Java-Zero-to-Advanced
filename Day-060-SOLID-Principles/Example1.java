// Day 060 · SOLID Principles
// Single responsibility and dependency inversion
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.ArrayList;
import java.util.List;

record Bill(String consumer, double units, double amount) { }

interface BillRepository { void save(Bill b); List<Bill> all(); }       // abstraction
interface Notifier { void send(String to, String message); }

class InMemoryBillRepository implements BillRepository {
    private final List<Bill> bills = new ArrayList<>();
    public void save(Bill b) { bills.add(b); }
    public List<Bill> all() { return List.copyOf(bills); }
}

class SmsNotifier implements Notifier {
    public void send(String to, String message) { System.out.println("  SMS to " + to + ": " + message); }
}

class BillCalculator {                                // S: only calculates
    double amount(double units) { return units <= 100 ? units * 3 : 300 + (units - 100) * 6; }
}

class BillingService {                                // D: depends on interfaces, injected
    private final BillCalculator calc;
    private final BillRepository repo;
    private final Notifier notifier;

    BillingService(BillCalculator calc, BillRepository repo, Notifier notifier) {
        this.calc = calc; this.repo = repo; this.notifier = notifier;
    }

    void generate(String consumer, double units) {
        Bill b = new Bill(consumer, units, calc.amount(units));
        repo.save(b);
        notifier.send(consumer, String.format("bill for %.0f units is Rs %.2f", units, b.amount()));
    }
}

public class Example1 {
    public static void main(String[] args) {
        BillRepository repo = new InMemoryBillRepository();
        BillingService service = new BillingService(new BillCalculator(), repo, new SmsNotifier());
        service.generate("98xxxxxx01", 85);
        service.generate("98xxxxxx02", 240);
        System.out.println("stored bills: " + repo.all().size());
        BillingService quiet = new BillingService(new BillCalculator(), repo, (to, msg) -> { });   // swap the notifier, no code change
        quiet.generate("98xxxxxx03", 10);
        System.out.println("stored bills: " + repo.all().size());
    }
}
