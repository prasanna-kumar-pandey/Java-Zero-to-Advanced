// Day 047 · Encapsulation and Access Modifiers
// A bank account that protects its balance
// Run: java Example1.java        (or: javac Example1.java && java Example1)
class BankAccount {
    private final String accountNo;
    private final String holder;
    private double balance;
    private int transactions;

    BankAccount(String accountNo, String holder, double opening) {
        if (opening < 1000) throw new IllegalArgumentException("minimum opening balance is 1000");
        this.accountNo = accountNo;
        this.holder = holder;
        this.balance = opening;
    }

    public String getAccountNo() { return accountNo; }
    public String getHolder() { return holder; }
    public double getBalance() { return balance; }
    public int getTransactions() { return transactions; }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("deposit must be positive");
        balance += amount;
        transactions++;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance - 1000) return false;    // keep the minimum balance
        balance -= amount;
        transactions++;
        return true;
    }
}

public class Example1 {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("SB-5501", "Nisha Verma", 5000);
        acc.deposit(2500);
        System.out.println("withdraw 6000: " + acc.withdraw(6000));
        System.out.println("withdraw 4000: " + acc.withdraw(4000));
        System.out.printf("%s %s balance %.2f after %d transactions%n", acc.getAccountNo(), acc.getHolder(), acc.getBalance(), acc.getTransactions());
        // acc.balance = 1_000_000;   compile error: balance has private access in BankAccount
        try {
            acc.deposit(-50);
        } catch (IllegalArgumentException e) {
            System.out.println("rejected: " + e.getMessage());
        }
    }
}
