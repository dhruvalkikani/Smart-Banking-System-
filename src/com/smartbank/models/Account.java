package com.smartbank.models;

public abstract class Account {
    protected String accountNumber;
    protected String customerName;
    protected double balance;

    public static final String BANK_NAME = "SmartBank";
    public static final String IFSC_CODE = "SMRT0001234";

    public Account(String accountNumber, String customerName, double balance) {
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.balance = balance;
    }

    public abstract double calculateMonthlyInterest();

    public void printAccountDetails() {
        System.out.println("Account Number: " + accountNumber +
                "\nCustomer Name: " + customerName +
                "\nBalance: " + balance +
                "\nBank: " + BANK_NAME +
                "\nIFSC: " + IFSC_CODE);
    }

    @Override
    public String toString() {
        return accountNumber + " | " + customerName + " | " + balance;
    }
}
