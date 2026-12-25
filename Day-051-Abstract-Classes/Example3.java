// Day 051 · Abstract Classes
// Abstract class constructors and partial implementations
// Run: java Example3.java        (or: javac Example3.java && java Example3)
abstract class Account {
    private static int counter = 0;
    protected final String id;
    protected double balance;

    protected Account(String prefix, double opening) {
        id = prefix + "-" + (++counter);
        balance = opening;
    }

    abstract double monthlyInterestRate();

    void applyInterest() { balance += balance * monthlyInterestRate(); }

    @Override
    public String toString() { return String.format("%s %.2f", id, balance); }
}

abstract class DepositAccount extends Account {          // still abstract: adds code, leaves a method open
    protected DepositAccount(String p, double o) { super(p, o); }
    void deposit(double x) { balance += x; }
}

class Savings extends DepositAccount {
    Savings(double o) { super("SAV", o); }
    double monthlyInterestRate() { return 0.035 / 12; }
}

class FixedDeposit extends Account {
    FixedDeposit(double o) { super("FD", o); }
    double monthlyInterestRate() { return 0.072 / 12; }
}

public class Example3 {
    public static void main(String[] args) {
        Savings s = new Savings(20_000);
        s.deposit(5_000);
        FixedDeposit fd = new FixedDeposit(100_000);
        for (int month = 0; month < 12; month++) { s.applyInterest(); fd.applyInterest(); }
        System.out.println("after a year: " + s + " | " + fd);
    }
}
