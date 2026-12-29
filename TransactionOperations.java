package com.banking;

public interface TransactionOperations {
    void deposit(double amount);
    void withdraw(double amount);
    void printTransactionHistory();
}
