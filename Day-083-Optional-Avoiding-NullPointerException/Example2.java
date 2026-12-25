// Day 083 · Optional: Avoiding NullPointerException
// Chaining with map, flatMap, filter and or
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.Map;
import java.util.Optional;

public class Example2 {
    record Address(String city, String pincode) { }
    record Customer(String name, Optional<Address> address) { }

    static final Map<String, Customer> db = Map.of(
        "c1", new Customer("Jasleen", Optional.of(new Address("Kurukshetra", "136119"))),
        "c2", new Customer("Kunal", Optional.empty()));

    static Optional<Customer> find(String id) { return Optional.ofNullable(db.get(id)); }

    static String pincodeOf(String id) {
        return find(id)
            .flatMap(Customer::address)              // Optional<Optional<Address>> avoided
            .map(Address::pincode)
            .filter(p -> p.matches("\\d{6}"))
            .or(() -> Optional.of("pincode unknown"))
            .get();
    }

    public static void main(String[] args) {
        for (String id : new String[] {"c1", "c2", "c3"}) System.out.println(id + " -> " + pincodeOf(id));
    }
}
