package com.smartbank;

import com.smartbank.models.*;
import com.smartbank.transactions.*;
import com.smartbank.util.*;

import java.util.*;
import java.util.stream.Collectors;

public class SmartBankApp {
    public static void main(String[] args) {
        // Upcasting
        Account acc = new SavingsAccount("ACC123", "John Doe", 5000);
        acc.printAccountDetails();

        // Downcasting
        if (acc instanceof SavingsAccount) {
            ((SavingsAccount) acc).applyCashback("festive");
        }

        // Enum usage
        AccountType type = AccountType.SAVINGS;
        switch (type) {
            case SAVINGS:
                System.out.println("High interest rate.");
                break;
            case CURRENT:
                System.out.println("Overdraft facility.");
                break;
            case LOAN:
                System.out.println("Quick disbursal.");
                break;
        }
        Arrays.stream(AccountType.values()).forEach(t ->
                System.out.println(t + " → Interest: " + t.getInterestRate() + "%"));

        // Lambda - Simple & Compound Interest
        InterestCalculator simple = (p, r, y) -> p * r * y / 100;
        InterestCalculator compound = (p, r, y) ->
                p * Math.pow(1 + r / 100, y) - p;

        System.out.println("Simple Interest: " + simple.calculate(10000, 5, 2));
        System.out.println("Compound Interest: " + compound.calculate(10000, 5, 2));

        // Varargs log
        Utils.printMessages("Transaction started", "Processing...", "Completed");

        // Transactions & Stream API
        List<TransactionProcessor> txns = Arrays.asList(
                new UPITransaction(), new CardTransaction(),
                new UPITransaction(), new CardTransaction()
        );

        // Process refund success list
        txns.stream()
                .filter(t -> t.refund(100))
                .forEach(t -> System.out.println(t.getClass().getSimpleName() + " refunded."));

        // Count UPI Transactions
        long countUPI = txns.stream()
                .filter(t -> t instanceof UPITransaction)
                .count();
        System.out.println("Number of UPI Transactions: " + countUPI);

        // Sort by class name
        List<String> sortedNames = txns.stream()
                .map(t -> t.getClass().getSimpleName())
                .distinct()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Sorted transaction types: " + sortedNames);
    }
}
