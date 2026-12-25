# Day 062 · OOP Practice Day: A Library Management Model

_Object-Oriented Programming_

## Putting OOP together
A small library system using: an abstract class (`LibraryItem`), inheritance (`Book`, `Dvd`), an interface (`Reservable`), an enum (`MemberType`), a record (`Loan`), encapsulation, a service class with a `Map`, polymorphic fine calculation, and validation with exceptions.

The program simulates borrowing, returning late and calculating fines; the second and third examples extend the model with search and a report.

## Examples

### Example 1: The library model and a borrowing simulation  ([`Example1.java`](Example1.java))

```java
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
```

### Example 2: Polymorphic search with an interface and lambdas  ([`Example2.java`](Example2.java))

```java
import java.util.List;
import java.util.function.Predicate;

interface Searchable { boolean matches(String query); }

abstract class Media implements Searchable {
    final String title; final int year;
    Media(String t, int y) { title = t; year = y; }
    public boolean matches(String q) { return title.toLowerCase().contains(q.toLowerCase()); }
    @Override public String toString() { return getClass().getSimpleName() + "(" + title + ", " + year + ")"; }
}

class EBook extends Media {
    final String author;
    EBook(String t, int y, String a) { super(t, y); author = a; }
    @Override public boolean matches(String q) { return super.matches(q) || author.toLowerCase().contains(q.toLowerCase()); }
}

class Podcast extends Media {
    final List<String> tags;
    Podcast(String t, int y, List<String> tags) { super(t, y); this.tags = tags; }
    @Override public boolean matches(String q) { return super.matches(q) || tags.contains(q.toLowerCase()); }
}

public class Example2 {
    public static void main(String[] args) {
        List<Media> catalog = List.of(
            new EBook("Renewable Energy Systems", 2021, "K. Iyer"),
            new EBook("Java for Engineers", 2024, "S. Grover"),
            new Podcast("Grid Talk", 2025, List.of("solar", "storage")),
            new Podcast("Code Chai", 2023, List.of("java", "career")));
        for (String q : new String[] {"java", "solar", "iyer"})
            System.out.println("'" + q + "' -> " + catalog.stream().filter(m -> m.matches(q)).toList());
        Predicate<Media> recent = m -> m.year >= 2024;
        System.out.println("recent: " + catalog.stream().filter(recent).toList());
    }
}
```

### Example 3: A text report built from objects with StringBuilder  ([`Example3.java`](Example3.java))

```java
import java.util.List;

record Copy(String title, String category, int copies, int issued) {
    int available() { return copies - issued; }
    double usage() { return 100.0 * issued / copies; }
}

public class Example3 {
    public static void main(String[] args) {
        List<Copy> stock = List.of(
            new Copy("Control Systems", "EE", 12, 11),
            new Copy("Data Structures", "CS", 20, 9),
            new Copy("Engineering Maths", "Common", 30, 27),
            new Copy("Power Electronics", "EE", 8, 2));
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-20s %-7s %6s %6s %6s%n", "Title", "Dept", "Copies", "Free", "Use%"));
        int totalCopies = 0, totalIssued = 0;
        for (Copy c : stock) {
            sb.append(String.format("%-20s %-7s %6d %6d %5.0f%%%s%n", c.title(), c.category(), c.copies(), c.available(), c.usage(), c.usage() > 85 ? "  <- buy more" : ""));
            totalCopies += c.copies();
            totalIssued += c.issued();
        }
        sb.append(String.format("%-28s %6d %6d %5.0f%%%n", "TOTAL", totalCopies, totalCopies - totalIssued, 100.0 * totalIssued / totalCopies));
        System.out.print(sb);
    }
}
```

## Practice

1. Add a `Magazine` item with a different loan period and fine.
2. Add reservations: a member can reserve an issued item and gets it when it is returned.
3. Print each member's current loans and total fines.
4. Draw a class diagram (boxes and arrows) for the library model.

---

[⬅ Day 061](../Day-061-Object-Cloning-Copy-Constructors-and-Shallow-vs-Deep-Copy/README.md) · [🏠 Home](../README.md) · [Day 063 ➡](../Day-063-Exceptions-try-catch-finally-and-the-Hierarchy/README.md)
