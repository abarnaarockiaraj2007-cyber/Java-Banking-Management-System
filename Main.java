package com.banking;

import java.util.Scanner;

public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static final Bank bank = new Bank();

    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("     JAVA BANKING MANAGEMENT SYSTEM");
        System.out.println("====================================");

        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1 -> createAccount();
                case 2 -> performDeposit();
                case 3 -> performWithdrawal();
                case 4 -> checkBalance();
                case 5 -> showHistory();
                case 6 -> bank.listAccounts();
                case 0 -> { running = false; System.out.println("Thank you for using our banking system."); }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
        input.close();
    }

    private static void showMenu() {
        System.out.println("\n--------------- MENU ---------------");
        System.out.println("1. Create account");
        System.out.println("2. Deposit money");
        System.out.println("3. Withdraw money");
        System.out.println("4. Check balance");
        System.out.println("5. View transaction history");
        System.out.println("6. Display all accounts");
        System.out.println("0. Exit");
    }

    private static void createAccount() {
        System.out.print("Customer ID: ");
        String id = input.nextLine().trim();
        System.out.print("Customer name: ");
        String name = input.nextLine().trim();
        System.out.print("Phone number: ");
        String phone = input.nextLine().trim();
        System.out.print("Account number: ");
        String accountNo = input.nextLine().trim();
        System.out.println("Account type: 1. Savings  2. Current");
        int type = readInt("Choose account type: ");
        double opening = readDouble("Opening balance (Savings requires at least Rs. 500): ");

        try {
            Customer customer = new Customer(id, name, phone);
            BankAccount account;
            if (type == 1) {
                if (opening < 500) { System.out.println("Savings account requires a minimum opening balance of Rs. 500."); return; }
                account = new SavingsAccount(accountNo, customer, opening);
            } else if (type == 2) {
                account = new CurrentAccount(accountNo, customer, opening);
            } else {
                System.out.println("Invalid account type."); return;
            }
            if (bank.addAccount(account)) System.out.println("Account created successfully.");
            else System.out.println("That account number already exists.");
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private static void performDeposit() {
        BankAccount account = getAccount();
        if (account != null) account.deposit(readDouble("Enter deposit amount: "));
    }

    private static void performWithdrawal() {
        BankAccount account = getAccount();
        if (account != null) account.withdraw(readDouble("Enter withdrawal amount: "));
    }

    private static void checkBalance() {
        BankAccount account = getAccount();
        if (account != null) {
            account.displayDetails();
        }
    }

    private static void showHistory() {
        BankAccount account = getAccount();
        if (account != null) account.printTransactionHistory();
    }

    private static BankAccount getAccount() {
        System.out.print("Enter account number: ");
        String number = input.nextLine().trim();
        BankAccount account = bank.findAccount(number);
        if (account == null) System.out.println("Account not found.");
        return account;
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(input.nextLine().trim()); }
            catch (NumberFormatException ex) { System.out.println("Please enter a valid whole number."); }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Double.parseDouble(input.nextLine().trim()); }
            catch (NumberFormatException ex) { System.out.println("Please enter a valid amount."); }
        }
    }
}
