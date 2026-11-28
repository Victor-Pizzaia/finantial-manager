package com.finantial.manager.transaction.exception;

import java.util.UUID;

public class TransactionAlreadyPaidException extends RuntimeException {
    public TransactionAlreadyPaidException(final UUID transactionId) {
        super(String.format("Transaction %s has already been paid", transactionId));
    }
}
