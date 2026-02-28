package bank;

import java.util.ArrayList;
import java.util.Scanner;

public class BankManagementSystem {

    static ArrayList<BankAccount> accounts = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static BankAccount findAccount(int accNo) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber() == accNo) {
                return acc;
            }
        }
        return null;
    }

    static void createAccount() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        if (findAccount(accNo) != null) {
            System.out.println("❌ Account already exists!");
            return;
        }

        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        System.out.print("Set 4-digit PIN: ");
        int pin = sc.nextInt();

        accounts.add(new BankAccount(accNo, name, balance, pin));
        System.out.println("✅ Account Created Successfully!");
    }

    static void depositMoney() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        BankAccount acc = findAccount(accNo);

        if (acc != null) {
            System.out.print("Enter Amount: ");
            acc.deposit(sc.nextDouble());
        } else {
            System.out.println("❌ Account Not Found!");
        }
    }

    static BankAccount login() {
        System.out.print("Enter Account Number: ");
        int accNo = sc.nextInt();

        BankAccount acc = findAccount(accNo);

        if (acc != null) {
            System.out.print("Enter PIN: ");
            int pin = sc.nextInt();

            if (acc.validatePin(pin)) {
                System.out.println("✅ Login Successful!");
                return acc;
            } else {
                System.out.println("❌ Incorrect PIN!");
            }
        } else {
            System.out.println("❌ Account Not Found!");
        }
        return null;
    }

    static void transferMoney(BankAccount sender) {
        System.out.print("Enter Receiver Account Number: ");
        int receiverAccNo = sc.nextInt();

        BankAccount receiver = findAccount(receiverAccNo);

        if (receiver != null) {
            System.out.print("Enter Amount: ");
            double amount = sc.nextDouble();

            if (amount > 0 && sender.getBalance() >= amount) {
                sender.withdraw(amount);
                receiver.deposit(amount);
                System.out.println("✅ Transfer Successful!");
            } else {
                System.out.println("❌ Transfer Failed!");
            }
        } else {
            System.out.println("❌ Receiver Account Not Found!");
        }
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n--- Bank Management System ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Login");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    createAccount();
                    break;

                case 2:
                    depositMoney();
                    break;

                case 3:
                    BankAccount loggedIn = login();

                    if (loggedIn != null) {
                        int subChoice;

                        do {
                            System.out.println("\n--- Account Menu ---");
                            System.out.println("1. Withdraw Money");
                            System.out.println("2. Check Balance");
                            System.out.println("3. Transfer Money");
                            System.out.println("4. Logout");
                            System.out.print("Enter your choice: ");

                            subChoice = sc.nextInt();

                            switch (subChoice) {

                                case 1:
                                    System.out.print("Enter Amount: ");
                                    loggedIn.withdraw(sc.nextDouble());
                                    break;

                                case 2:
                                    loggedIn.displayBalance();
                                    break;

                                case 3:
                                    transferMoney(loggedIn);
                                    break;

                                case 4:
                                    System.out.println("Logged Out Successfully!");
                                    break;

                                default:
                                    System.out.println("Invalid Choice!");
                            }

                        } while (subChoice != 4);
                    }
                    break;

                case 4:
                    System.out.println("Exiting System...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);
    }
}
