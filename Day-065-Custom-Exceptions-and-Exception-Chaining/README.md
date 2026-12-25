# Day 065 · Custom Exceptions and Exception Chaining

_Exception Handling_

## Your own exception classes
```java
class InsufficientBalanceException extends Exception {       // checked
    private static final long serialVersionUID = 1L;         // exceptions are Serializable
    private final double shortBy;
    InsufficientBalanceException(String msg, double shortBy) {
        super(msg);
        this.shortBy = shortBy;
    }
    double getShortBy() { return shortBy; }
}
```
- Extend `Exception` for checked, `RuntimeException` for unchecked.
- Provide constructors `(String message)` and `(String message, Throwable cause)`.
- Add fields that help the caller react (amount short, error code, field name).
- Name ends with `Exception`.

## Chaining
`new ServiceException("could not bill", cause)` keeps the original exception; `getCause()` walks the chain and the stack trace shows "Caused by: …".

## Exception hierarchy for an app
A base `AppException` with subclasses (`ValidationException`, `NotFoundException`) lets callers catch broadly or narrowly.

## Examples

### Example 1: A checked custom exception with extra data  ([`Example1.java`](Example1.java))

```java
class InsufficientBalanceException extends Exception {
    private static final long serialVersionUID = 1L;
    private final double shortBy;

    InsufficientBalanceException(String message, double shortBy) {
        super(message);
        this.shortBy = shortBy;
    }

    double getShortBy() { return shortBy; }
}

class Wallet {
    private double balance;
    Wallet(double b) { balance = b; }

    void pay(String to, double amount) throws InsufficientBalanceException {
        if (amount > balance)
            throw new InsufficientBalanceException("cannot pay Rs " + amount + " to " + to, amount - balance);
        balance -= amount;
        System.out.printf("paid Rs %.2f to %s, left %.2f%n", amount, to, balance);
    }
}

public class Example1 {
    public static void main(String[] args) {
        Wallet w = new Wallet(1500);
        String[] payees = {"Canteen", "Bookshop", "Hostel mess"};
        double[] amounts = {220, 640, 900};
        for (int i = 0; i < payees.length; i++) {
            try {
                w.pay(payees[i], amounts[i]);
            } catch (InsufficientBalanceException e) {
                System.out.printf("%s (short by Rs %.2f) -> please top up%n", e.getMessage(), e.getShortBy());
            }
        }
    }
}
```

### Example 2: An exception hierarchy for an application  ([`Example2.java`](Example2.java))

```java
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
```

### Example 3: Exception chaining: following the causes  ([`Example3.java`](Example3.java))

```java
class DatabaseException extends Exception {
    private static final long serialVersionUID = 1L;
    DatabaseException(String m, Throwable cause) { super(m, cause); }
}

class BillingException extends Exception {
    private static final long serialVersionUID = 1L;
    BillingException(String m, Throwable cause) { super(m, cause); }
}

public class Example3 {
    static void queryDb() throws DatabaseException {
        try {
            Integer.parseInt("12.5kWh");                         // the root problem
        } catch (NumberFormatException e) {
            throw new DatabaseException("corrupt reading in table meter_data", e);
        }
    }

    static void generateBill() throws BillingException {
        try {
            queryDb();
        } catch (DatabaseException e) {
            throw new BillingException("could not generate the November bill", e);
        }
    }

    public static void main(String[] args) {
        try {
            generateBill();
        } catch (BillingException e) {
            int level = 0;
            for (Throwable t = e; t != null; t = t.getCause())
                System.out.println("  ".repeat(level++) + t.getClass().getSimpleName() + ": " + t.getMessage());
        }
    }
}
```

## Practice

1. Create `InvalidMarksException` (checked) and use it in a `setMarks` method.
2. Create an unchecked `SeatNotAvailableException` with the seat number as a field.
3. Wrap a `NumberFormatException` in your own exception and print the cause chain.
4. Should your custom exception be checked or unchecked? Give a rule of thumb.

---

[⬅ Day 064](../Day-064-Checked-vs-Unchecked-Exceptions-throw-and-throws/README.md) · [🏠 Home](../README.md) · [Day 066 ➡](../Day-066-try-with-resources-Assertions-and-Best-Practices/README.md)
