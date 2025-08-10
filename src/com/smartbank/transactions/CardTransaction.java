package com.smartbank.transactions;

import com.smartbank.util.Logger;

public class CardTransaction implements TransactionProcessor, Logger {
    @Override
    public void process(double amount) {
        if (TransactionProcessor.validate(amount)) {
            logInfo("Card Payment processed: " + amount);
        } else {
            logInfo("Invalid Card transaction");
        }
    }

    @Override
    public boolean refund(double amount) {
        if (TransactionProcessor.validate(amount)) {
            logInfo("Card Refund processed: " + amount);
            return true;
        }
        return false;
    }
}
