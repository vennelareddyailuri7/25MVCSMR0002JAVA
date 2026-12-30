package PRACTICAL.session3;


class BankAccount {

    // Private fields
    private String accountHolder;
    private int accountNumber;
    private double balance;

    // Constructor
    BankAccount(String name, int number, double initialBalance) {
        accountHolder = name;
        accountNumber = number;

        if (initialBalance >= 0) {
            balance = initialBalance;
        } else {
            balance = 0;
        }
    }

    // Accessors (Getters)
    public String getAccountHolder() {
        return accountHolder;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    // Mutator (Setter)
    public void setBalance(double amount) {
        if (amount >= 0) {
            balance = amount;
            System.out.println("Balance updated successfully.");
        } else {
            System.out.println("Invalid amount! Balance cannot be negative.");
        }
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Invalid withdrawal!");
        }
    }

    public void display() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

// Driver class
public class BankAccountDemo {
    public static void main(String[] args) {

        BankAccount b1 = new BankAccount("Ananya", 101, 5000);

        System.out.println("Initial Details:");
        b1.display();

        System.out.println("\nTest 1: Valid balance update");
        b1.setBalance(7000);
        System.out.println("Balance: " + b1.getBalance());

        System.out.println("\nTest 2: Negative balance update");
        b1.setBalance(-2000);
        System.out.println("Balance: " + b1.getBalance());

        System.out.println("\nTest 3: Valid deposit");
        b1.deposit(1000);
        System.out.println("Balance: " + b1.getBalance());

        System.out.println("\nTest 4: Invalid withdrawal");
        b1.withdraw(10000);
        System.out.println("Balance: " + b1.getBalance());

        System.out.println("\nTest 5: Direct access attempt");
        // b1.balance = -5000;
        // Error: balance has private access in BankAccount
    }
}
