package com.reconciliation.financial_reconciliation_engine.domain;

public enum ReconciliationStatus {
    MATCHED,
    AMOUNT_MISMATCH,
    CURRENCY_MISMATCH,
    MISSING_EXTERNAL
}