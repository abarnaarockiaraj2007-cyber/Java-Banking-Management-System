package com.banking;

public class SavingsAccount extends BankAccount {
    private static final double MINIMUM_BALANCE = 500.0;

    public SavingsAccount(String accountNumber, Customer customer, double openingBalance) {
        super(accountNumber, customer, openingBalance);
    }

    @Override public String getAccountType() { return "Savings"; }
    @Override protected double minimumBalance() { return MINIMUM_BALANCE; }
}
