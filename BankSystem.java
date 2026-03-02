class BankAccount {
    private String accountNumber;
    private double balance;

    // Constructor
    BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public double getBalance() {
        return balance;
    }
}

class SavingsAccount extends BankAccount {
    SavingsAccount(String accNo, double bal) {
        super(accNo, bal);
    }

    // Override withdraw
    public void withdraw(double amount) {
        if (amount <= getBalance()) {
            super.withdraw(amount);
        } else {
            System.out.println("Cannot withdraw from Savings Account!");
        }
    }
}

class CurrentAccount extends BankAccount {
    CurrentAccount(String accNo, double bal) {
        super(accNo, bal);
    }

    // Overdraft allowed
    public void withdraw(double amount) {
        System.out.println("Current Account Withdrawal: " + amount);
    }
}

public class BankSystem {
    public static void main(String[] args) {

        SavingsAccount s = new SavingsAccount("S101", 5000);
        s.deposit(1000);
        s.withdraw(2000);
        System.out.println("Balance: " + s.getBalance());

        CurrentAccount c = new CurrentAccount("C101", 3000);
        c.withdraw(5000);
    }
}
