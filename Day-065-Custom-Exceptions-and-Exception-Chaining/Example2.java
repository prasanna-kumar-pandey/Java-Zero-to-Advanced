// Day 065 · Custom Exceptions and Exception Chaining
// An exception hierarchy for an application
// Run: java Example2.java        (or: javac Example2.java && java Example2)
import java.util.Map;

class AppException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    private final int code;
    AppException(int code, String message) { super(message); this.code = code; }
    int code() { return code; }
}

class ValidationException extends AppException {
    private static final long serialVersionUID = 1L;
    ValidationException(String field, String problem) { super(400, field + ": " + problem); }
}

class NotFoundException extends AppException {
    private static final long serialVersionUID = 1L;
    NotFoundException(String what) { super(404, what + " not found"); }
}

public class Example2 {
    static final Map<String, Double> meters = Map.of("EM-1", 1520.5, "EM-2", 880.0);

    static double reading(String meterId) {
        if (meterId == null || !meterId.matches("EM-\\d+")) throw new ValidationException("meterId", "must look like EM-<number>");
        Double r = meters.get(meterId);
        if (r == null) throw new NotFoundException("meter " + meterId);
        return r;
    }

    public static void main(String[] args) {
        for (String id : new String[] {"EM-1", "EM-9", "meter one", "EM-2"}) {
            try {
                System.out.println(id + " -> " + reading(id) + " kWh");
            } catch (NotFoundException e) {
                System.out.println(id + " -> HTTP " + e.code() + " (not found): " + e.getMessage());
            } catch (AppException e) {                                         // any other app error
                System.out.println(id + " -> HTTP " + e.code() + ": " + e.getMessage());
            }
        }
    }
}
