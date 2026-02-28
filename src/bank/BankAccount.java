package bank;

public class BankAccount {

    private int accountNumber;
    private String name;
    private double balance;
    private int pin;

    public BankAccount(int accountNumber, String name, double balance, int pin) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
        this.pin = pin;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public boolean validatePin(int enteredPin) {
        return this.pin == enteredPin;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Invalid amount!");
            return;
        }
        balance += amount;
        System.out.println("✅ Amount Deposited Successfully!");
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Invalid amount!");
            return;
        }

        if (amount <= balance) {
            balance -= amount;
            System.out.println("✅ Amount Withdrawn Successfully!");
        } else {
            System.out.println("❌ Insufficient Balance!");
        }
    }

    public void displayBalance() {
        System.out.println("Account Holder: " + name);
        System.out.println("Current Balance: ₹" + balance);
    }
}