// Day 083 · Optional: Avoiding NullPointerException
// Returning Optional from a lookup
// Run: java Example1.java        (or: javac Example1.java && java Example1)
import java.util.List;
import java.util.Optional;

record User(String id, String name, String email) { }

public class Example1 {
    static final List<User> users = List.of(new User("u1", "Harleen", "harleen@example.com"), new User("u2", "Ishaan", null));

    static Optional<User> findById(String id) {
        return users.stream().filter(u -> u.id().equals(id)).findFirst();
    }

    public static void main(String[] args) {
        System.out.println("u1 present? " + findById("u1").isPresent() + ", u9 empty? " + findById("u9").isEmpty());
        System.out.println("name of u1: " + findById("u1").map(User::name).orElse("unknown"));
        System.out.println("name of u9: " + findById("u9").map(User::name).orElse("unknown"));
        findById("u1").ifPresent(u -> System.out.println("hello " + u.name()));
        findById("u9").ifPresentOrElse(u -> System.out.println("hello " + u.name()), () -> System.out.println("no such user u9"));

        String email = findById("u2").map(User::email).orElse("no email on file");     // map turns null into empty
        System.out.println("u2 email: " + email);
        try {
            findById("u9").orElseThrow(() -> new IllegalArgumentException("user u9 not found"));
        } catch (IllegalArgumentException e) {
            System.out.println("orElseThrow: " + e.getMessage());
        }
    }
}
