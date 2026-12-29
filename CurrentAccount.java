package com.banking;

public class CurrentAccount extends BankAccount {
    public CurrentAccount(String accountNumber, Customer customer, double openingBalance) {
        super(accountNumber, customer, openingBalance);
    }

    @Override public String getAccountType() { return "Current"; }
    @Override protected double minimumBalance() { return 0.0; }
}
