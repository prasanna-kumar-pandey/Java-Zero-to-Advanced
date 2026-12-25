// Day 087 · Random, UUID, Objects, System and Runtime
// UUID and the Objects helper class
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.Objects;
import java.util.UUID;

public class Example2 {
    record Device(String id, String name) {
        Device {
            Objects.requireNonNull(name, "name must not be null");
            id = Objects.requireNonNullElse(id, UUID.randomUUID().toString());
        }
    }

    public static void main(String[] args) {
        UUID u = UUID.randomUUID();
        System.out.println("UUID length " + u.toString().length() + ", version " + u.version());
        UUID fixed = UUID.nameUUIDFromBytes("meter-EM-7".getBytes());
        System.out.println("name-based UUID is repeatable: " + fixed.equals(UUID.nameUUIDFromBytes("meter-EM-7".getBytes())));

        Device d1 = new Device(null, "Inverter");
        Device d2 = new Device("DEV-42", "Battery");
        System.out.println("auto id length " + d1.id().length() + ", given id " + d2.id());
        try { new Device("x", null); } catch (NullPointerException e) { System.out.println("rejected: " + e.getMessage()); }

        String a = null, b = "x";
        System.out.println("Objects.equals(null, x) " + Objects.equals(a, b) + ", Objects.equals(null, null) " + Objects.equals(null, null));
        System.out.println("Objects.toString(null, \"-\") = " + Objects.toString(a, "-") + ", isNull " + Objects.isNull(a) + ", hash " + (Objects.hash(1, "a") == Objects.hash(1, "a")));
        try { Objects.checkIndex(5, 3); } catch (IndexOutOfBoundsException e) { System.out.println("checkIndex: " + e.getMessage()); }
    }
}
