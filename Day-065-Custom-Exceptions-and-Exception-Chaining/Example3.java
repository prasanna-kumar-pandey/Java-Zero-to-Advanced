// Day 065 · Custom Exceptions and Exception Chaining
// Exception chaining: following the causes
// Run: java Example3.java        (or: javac Example3.java && java Example3)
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
