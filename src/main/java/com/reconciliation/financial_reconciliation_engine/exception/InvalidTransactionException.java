package com.reconciliation.financial_reconciliation_engine.exception;
public class InvalidTransactionException extends RuntimeException {

    public InvalidTransactionException(String message) {
        super(message);
    }
}
