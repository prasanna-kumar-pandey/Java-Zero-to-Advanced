# Day 060 · SOLID Principles

_Object-Oriented Programming_

## Five design principles for maintainable OOP code
| Letter | Principle | In one line |
|--------|-----------|-------------|
| **S** | Single Responsibility | a class should have one reason to change |
| **O** | Open/Closed | open for extension, closed for modification (add classes, don't edit old ones) |
| **L** | Liskov Substitution | a subclass must work wherever its parent is expected |
| **I** | Interface Segregation | many small interfaces beat one fat interface |
| **D** | Dependency Inversion | depend on abstractions (interfaces), not concrete classes; inject dependencies |

## Signs of trouble
- A class named `Manager` / `Utils` that does everything (S).
- A long `if/else` or `switch` on a type field that you edit for every new type (O).
- A subclass that throws `UnsupportedOperationException` for an inherited method (L, I).
- `new MySqlDatabase()` inside business logic (D).

## Examples

### Example 1: Single responsibility and dependency inversion  ([`Example1.java`](Example1.java))

```java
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
```

### Example 2: Open/Closed: add new behaviour without editing old code  ([`Example2.java`](Example2.java))

```java
import java.util.List;

interface DiscountRule {
    double apply(double amount);
    String name();
}

class FestiveDiscount implements DiscountRule {
    public double apply(double a) { return a * 0.90; }
    public String name() { return "festive 10%"; }
}

class BulkDiscount implements DiscountRule {
    public double apply(double a) { return a > 50_000 ? a - 3_000 : a; }
    public String name() { return "bulk Rs 3000"; }
}

class StudentDiscount implements DiscountRule {           // NEW rule: no existing class was modified
    public double apply(double a) { return a * 0.95; }
    public String name() { return "student 5%"; }
}

class Checkout {
    private final List<DiscountRule> rules;
    Checkout(List<DiscountRule> rules) { this.rules = rules; }
    double total(double amount) {
        for (DiscountRule r : rules) {
            double next = r.apply(amount);
            System.out.printf("  %-14s %10.2f -> %10.2f%n", r.name(), amount, next);
            amount = next;
        }
        return amount;
    }
}

public class Example2 {
    public static void main(String[] args) {
        Checkout c = new Checkout(List.of(new FestiveDiscount(), new BulkDiscount(), new StudentDiscount()));
        System.out.printf("payable %.2f%n", c.total(62_000));
    }
}
```

### Example 3: Liskov substitution and interface segregation  ([`Example3.java`](Example3.java))

```java
interface Readable { String read(); }
interface Writable { void write(String data); }

class ReadOnlyConfig implements Readable {                // only what it can really do
    public String read() { return "voltage=230"; }
}

class LogFile implements Readable, Writable {
    private final StringBuilder content = new StringBuilder();
    public String read() { return content.toString(); }
    public void write(String data) { content.append(data).append(';'); }
}

class Bird { String move() { return "walks"; } }
class FlyingBird extends Bird { String fly() { return "flies"; } }
class Sparrow extends FlyingBird { }
class Penguin extends Bird { @Override String move() { return "waddles and swims"; } }   // no fly() to break

public class Example3 {
    static void backup(Readable source, Writable target) { target.write(source.read()); }

    public static void main(String[] args) {
        LogFile log = new LogFile();
        backup(new ReadOnlyConfig(), log);
        backup(new ReadOnlyConfig(), log);
        System.out.println("log: " + log.read());

        Bird[] birds = {new Sparrow(), new Penguin()};
        for (Bird b : birds) {                             // every Bird works where a Bird is expected
            String s = b.getClass().getSimpleName() + " " + b.move();
            if (b instanceof FlyingBird f) s += " and " + f.fly();
            System.out.println(s);
        }
    }
}
```

## Practice

1. Split a `Report` class that loads data, calculates and prints into three classes.
2. Replace a `switch (shape.type)` area calculation with polymorphism.
3. Why does `Square extends Rectangle` with `setWidth/setHeight` violate Liskov?
4. Inject a fake repository into a service to test it without a database.

---

[⬅ Day 059](../Day-059-Immutability-Composition-and-Object-Relationships/README.md) · [🏠 Home](../README.md) · [Day 061 ➡](../Day-061-Object-Cloning-Copy-Constructors-and-Shallow-vs-Deep-Copy/README.md)
