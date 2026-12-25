# Day 047 · Encapsulation and Access Modifiers

_Object-Oriented Programming_

## Encapsulation
Make fields `private` and give controlled access through methods:
```java
public class BankAccount {
    private double balance;                       // hidden

    public double getBalance() { return balance; }   // read access
    public void deposit(double amt) {                // write access with validation
        if (amt <= 0) throw new IllegalArgumentException("amount must be positive");
        balance += amt;
    }
}
```
Benefits: validation, invariants that always hold (balance never negative), freedom to change the internal representation, read-only or write-only properties.

## Access modifiers
| Modifier | Same class | Same package | Subclass (other package) | Everywhere |
|----------|:---------:|:------------:|:------------------------:|:----------:|
| `private` | ✓ | | | |
| *(default / package-private)* | ✓ | ✓ | | |
| `protected` | ✓ | ✓ | ✓ | |
| `public` | ✓ | ✓ | ✓ | ✓ |

Top-level classes can only be `public` or package-private. Rule of thumb: **fields private, methods as restrictive as possible**.

## Getters and setters
Naming: `getName()`, `setName(...)`, `isActive()` for booleans. Don't add setters automatically — only where change makes sense.

## Examples

### Example 1: A bank account that protects its balance  ([`Example1.java`](Example1.java))

```java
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
```

### Example 2: Validation in setters and a computed read-only property  ([`Example2.java`](Example2.java))

```java
class Battery {
    private final double capacityAh;
    private double chargeAh;
    private double temperatureC = 25;

    Battery(double capacityAh) { this.capacityAh = capacityAh; }

    public double getStateOfCharge() { return 100 * chargeAh / capacityAh; }    // computed, no field

    public void setTemperatureC(double t) {
        if (t < -20 || t > 60) throw new IllegalArgumentException("temperature out of safe range: " + t);
        temperatureC = t;
    }

    public double getTemperatureC() { return temperatureC; }

    public void charge(double ah) { chargeAh = Math.min(capacityAh, chargeAh + ah); }

    public double discharge(double ah) {
        double given = Math.min(ah, chargeAh);
        chargeAh -= given;
        return given;
    }
}

public class Example2 {
    public static void main(String[] args) {
        Battery b = new Battery(150);
        b.charge(120);
        System.out.printf("SoC %.1f%%%n", b.getStateOfCharge());
        System.out.println("asked 200 Ah, got " + b.discharge(200) + " Ah, SoC now " + b.getStateOfCharge() + "%");
        b.charge(500);
        System.out.println("overcharge is clipped: SoC " + b.getStateOfCharge() + "%");
        b.setTemperatureC(41.5);
        System.out.println("temperature " + b.getTemperatureC());
        try { b.setTemperatureC(85); } catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
    }
}
```

### Example 3: Changing the internal representation without breaking users  ([`Example3.java`](Example3.java))

```java
class Temperature {
    private double kelvin;                         // internal unit can change freely

    private Temperature(double kelvin) {
        if (kelvin < 0) throw new IllegalArgumentException("below absolute zero");
        this.kelvin = kelvin;
    }

    static Temperature ofCelsius(double c) { return new Temperature(c + 273.15); }
    static Temperature ofFahrenheit(double f) { return new Temperature((f - 32) * 5 / 9 + 273.15); }

    double celsius() { return kelvin - 273.15; }
    double fahrenheit() { return celsius() * 9 / 5 + 32; }
    double kelvin() { return kelvin; }

    void warmBy(double degrees) { kelvin += degrees; }
}

public class Example3 {
    public static void main(String[] args) {
        Temperature t = Temperature.ofCelsius(25);
        t.warmBy(10);
        System.out.printf("%.2f C = %.2f F = %.2f K%n", t.celsius(), t.fahrenheit(), t.kelvin());
        Temperature body = Temperature.ofFahrenheit(98.6);
        System.out.printf("body temperature %.1f C%n", body.celsius());
        try { Temperature.ofCelsius(-300); } catch (IllegalArgumentException e) { System.out.println("error: " + e.getMessage()); }
    }
}
```

## Practice

1. Write an `Employee` class whose salary can only be raised (never lowered) through a method.
2. Write a `Password` class that stores a hash only and has `matches(String)`.
3. Which access modifier would you give to a helper method used only inside its class?
4. Make a `Marks` class that rejects marks outside 0–100.

---

[⬅ Day 046](../Day-046-static-Members-Static-and-Instance-Initializer-Blocks/README.md) · [🏠 Home](../README.md) · [Day 048 ➡](../Day-048-Packages-and-Imports/README.md)
