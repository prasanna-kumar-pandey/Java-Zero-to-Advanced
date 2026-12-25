// Day 062 · OOP Practice Day: A Library Management Model
// The library model and a borrowing simulation
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

enum MemberType {
    STUDENT(3, 14), FACULTY(10, 30);
    final int maxLoans; final int loanDays;
    MemberType(int maxLoans, int loanDays) { this.maxLoans = maxLoans; this.loanDays = loanDays; }
}

record Member(String id, String name, MemberType type) { }

abstract class LibraryItem {
    private final String id, title;
    private boolean available = true;
    protected LibraryItem(String id, String title) { this.id = id; this.title = title; }
    String id() { return id; }
    String title() { return title; }
    boolean isAvailable() { return available; }
    void setAvailable(boolean a) { available = a; }
    abstract double finePerDay();
    @Override public String toString() { return getClass().getSimpleName() + " '" + title + "'"; }
}

class Book extends LibraryItem {
    Book(String id, String title) { super(id, title); }
    double finePerDay() { return 2; }
}

class Dvd extends LibraryItem {
    Dvd(String id, String title) { super(id, title); }
    double finePerDay() { return 10; }
}

record Loan(LibraryItem item, Member member, LocalDate issued, LocalDate due) { }

class Library {
    private final Map<String, LibraryItem> items = new LinkedHashMap<>();
    private final List<Loan> loans = new ArrayList<>();

    void add(LibraryItem i) { items.put(i.id(), i); }

    Loan borrow(String itemId, Member m, LocalDate today) {
        LibraryItem item = items.get(itemId);
        if (item == null) throw new IllegalArgumentException("no item " + itemId);
        if (!item.isAvailable()) throw new IllegalStateException(item.title() + " is already issued");
        long current = loans.stream().filter(l -> l.member().equals(m)).count();
        if (current >= m.type().maxLoans) throw new IllegalStateException(m.name() + " reached the loan limit");
        item.setAvailable(false);
        Loan loan = new Loan(item, m, today, today.plusDays(m.type().loanDays));
        loans.add(loan);
        return loan;
    }

    double giveBack(String itemId, LocalDate today) {
        Loan loan = loans.stream().filter(l -> l.item().id().equals(itemId)).findFirst().orElseThrow();
        loans.remove(loan);
        loan.item().setAvailable(true);
        long late = Math.max(0, ChronoUnit.DAYS.between(loan.due(), today));
        return late * loan.item().finePerDay();                 // polymorphic fine
    }
}

public class Example1 {
    public static void main(String[] args) {
        Library lib = new Library();
        lib.add(new Book("B1", "Power System Analysis"));
        lib.add(new Book("B2", "Electric Machines"));
        lib.add(new Dvd("D1", "Smart Grid Lectures"));
        Member s = new Member("S01", "Aditi", MemberType.STUDENT);
        Member f = new Member("F01", "Dr. Mohan Das", MemberType.FACULTY);
        LocalDate d = LocalDate.of(2026, 11, 1);

        System.out.println(lib.borrow("B1", s, d));
        System.out.println(lib.borrow("D1", s, d));
        try { lib.borrow("B1", f, d); } catch (IllegalStateException e) { System.out.println("error: " + e.getMessage()); }
        System.out.println("B1 returned on 20 Nov, fine Rs " + lib.giveBack("B1", LocalDate.of(2026, 11, 20)));
        System.out.println("D1 returned on 18 Nov, fine Rs " + lib.giveBack("D1", LocalDate.of(2026, 11, 18)));
        System.out.println("faculty borrows B1 now: due " + lib.borrow("B1", f, LocalDate.of(2026, 11, 21)).due());
    }
}
