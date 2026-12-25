// Day 092 · Serialization: Saving Objects
// Saving and loading a list of records as an application state file
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

record Expense(String date, String category, double amount) implements Serializable { }

public class Example2 {
    static final Path STORE = Path.of("expenses.ser");

    static void save(List<Expense> list) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(STORE))) {
            out.writeObject(new ArrayList<>(list));
        }
    }

    @SuppressWarnings("unchecked")                   // the cast from Object cannot be checked by the compiler
    static List<Expense> load() throws IOException, ClassNotFoundException {
        if (!Files.exists(STORE)) return new ArrayList<>();
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(STORE))) {
            return (List<Expense>) in.readObject();
        }
    }

    public static void main(String[] args) throws Exception {
        List<Expense> list = load();
        System.out.println("first run, loaded " + list.size());
        list.add(new Expense("2026-11-24", "food", 240));
        list.add(new Expense("2026-11-25", "books", 899));
        save(list);

        List<Expense> again = load();                        // "second run"
        again.add(new Expense("2026-11-26", "travel", 150));
        save(again);
        List<Expense> finalList = load();
        System.out.println("after two runs: " + finalList.size() + " expenses, total Rs " + finalList.stream().mapToDouble(Expense::amount).sum());
        finalList.forEach(System.out::println);
        Files.delete(STORE);
    }
}
