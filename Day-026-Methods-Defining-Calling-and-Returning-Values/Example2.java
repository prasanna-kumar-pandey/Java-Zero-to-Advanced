// Day 026 · Methods: Defining, Calling and Returning Values
// Static vs instance methods
// Run: java Example2.java        (or: javac Example2.java && java Example2)
public class Example2 {
    private double balance;                          // instance state

    void deposit(double amount) { balance += amount; }          // instance method: uses this object's balance
    double getBalance() { return balance; }

    static double simpleInterest(double p, double rate, double years) {   // static: needs no object
        return p * rate * years / 100;
    }

    public static void main(String[] args) {
        System.out.println("interest = " + simpleInterest(10_000, 7, 2));     // no object needed
        Example2 account = new Example2();                    // instance methods need an object
        account.deposit(5000);
        account.deposit(2500);
        System.out.println("balance = " + account.getBalance());
        // getBalance();   compile error: non-static method cannot be referenced from a static context
    }
}
