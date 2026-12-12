package com.reconciliation.financial_reconciliation_engine.repository;

import com.reconciliation.financial_reconciliation_engine.domain.BankTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankTransactionRepository
        extends JpaRepository<BankTransaction, Long> {
}