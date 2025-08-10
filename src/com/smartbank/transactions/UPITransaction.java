package com.smartbank.transactions;

import com.smartbank.util.Logger;

public class UPITransaction implements TransactionProcessor, Logger {
    @Override
    public void process(double amount) {
        if (TransactionProcessor.validate(amount)) {
            logInfo("UPI Payment processed: " + amount);
        } else {
            logInfo("Invalid UPI amount");
        }
    }

    @Override
    public boolean refund(double amount) {
        if (TransactionProcessor.validate(amount)) {
            logInfo("UPI Refund processed: " + amount);
            return true;
        }
        return false;
    }
}
