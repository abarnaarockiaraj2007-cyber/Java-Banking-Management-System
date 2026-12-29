package com.banking;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class BankAccount implements TransactionOperations {
    private final String accountNumber;
    private final Customer customer;
    private double balance;
    private final List<Transaction> transactions = new ArrayList<>();

    protected BankAccount(String accountNumber, Customer customer, double openingBalance) {
        if (openingBalance < 0) throw new IllegalArgumentException("Opening balance cannot be negative.");
        this.accountNumber = accountNumber;
        this.customer = customer;
        this.balance = openingBalance;
        if (openingBalance > 0) record("OPENING", openingBalance);
    }

    public String getAccountNumber() { return accountNumber; }
    public Customer getCustomer() { return customer; }
    public double getBalance() { return balance; }
    public abstract String getAccountType();
    protected abstract double minimumBalance();

    @Override
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return;
        }
        balance += amount;
        record("DEPOSIT", amount);
        System.out.printf("Deposit successful. New balance: Rs. %.2f%n", balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
        } else if (balance - amount < minimumBalance()) {
            System.out.printf("Insufficient balance. Minimum balance for this account is Rs. %.2f%n", minimumBalance());
        } else {
            balance -= amount;
            record("WITHDRAW", amount);
            System.out.printf("Withdrawal successful. New balance: Rs. %.2f%n", balance);
        }
    }

    private void record(String type, double amount) {
        transactions.add(new Transaction(type, amount, balance));
    }

    @Override
    public void printTransactionHistory() {
        System.out.println("\n--- Transaction History: " + accountNumber + " ---");
        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        for (Transaction transaction : Collections.unmodifiableList(transactions)) {
            System.out.println(transaction);
        }
    }

    public void displayDetails() {
        System.out.println("\nAccount Number : " + accountNumber);
        System.out.println("Customer       : " + customer.getName());
        System.out.println("Account Type   : " + getAccountType());
        System.out.printf("Balance        : Rs. %.2f%n", balance);
    }
}
