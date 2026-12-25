// Day 065 · Custom Exceptions and Exception Chaining
// A checked custom exception with extra data
// Run: java Example1.java        (or: javac Example1.java && java Example1)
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
