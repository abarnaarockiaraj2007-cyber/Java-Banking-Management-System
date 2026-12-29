package com.banking;

public class Customer {
    private final String customerId;
    private final String name;
    private final String phone;

    public Customer(String customerId, String name, String phone) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
    }

    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getPhone() { return phone; }

    @Override
    public String toString() {
        return name + " (Customer ID: " + customerId + ", Phone: " + phone + ")";
    }
}
