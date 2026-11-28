package com.finantial.manager.transaction.exception;

import java.util.UUID;

public class TransactionNotReadyForPaymentException extends RuntimeException {
    public TransactionNotReadyForPaymentException(final UUID transactionId) {
        super(String.format("Transaction %s is not ready for payment", transactionId));
    }
}
