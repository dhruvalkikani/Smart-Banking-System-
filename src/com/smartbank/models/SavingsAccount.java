package com.smartbank.models;

public class SavingsAccount extends Account {
    public SavingsAccount(String accountNumber, String customerName, double balance) {
        super(accountNumber, customerName, balance);
    }

    @Override
    public double calculateMonthlyInterest() {
        return (balance * 0.04) / 12; // 4% annual interest
    }

    public void applyCashback(String type) {
        if ("festive".equalsIgnoreCase(type)) {
            balance += 100;
        }
    }

    public void applyCashback(String type, double percent) {
        if ("special".equalsIgnoreCase(type)) {
            balance += balance * (percent / 100);
        }
    }
}
