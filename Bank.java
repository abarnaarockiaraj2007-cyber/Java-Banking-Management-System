package com.banking;

import java.util.LinkedHashMap;
import java.util.Map;

public class Bank {
    private final Map<String, BankAccount> accounts = new LinkedHashMap<>();

    public boolean addAccount(BankAccount account) {
        if (accounts.containsKey(account.getAccountNumber())) return false;
        accounts.put(account.getAccountNumber(), account);
        return true;
    }

    public BankAccount findAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    public void listAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts have been created.");
            return;
        }
        for (BankAccount account : accounts.values()) account.displayDetails();
    }
}
