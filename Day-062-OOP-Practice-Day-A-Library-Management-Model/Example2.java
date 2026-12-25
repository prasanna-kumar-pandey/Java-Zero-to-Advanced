// Day 062 · OOP Practice Day: A Library Management Model
// Polymorphic search with an interface and lambdas
// Run: java Example2.java        (or: javac Example2.java && java Example2)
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
