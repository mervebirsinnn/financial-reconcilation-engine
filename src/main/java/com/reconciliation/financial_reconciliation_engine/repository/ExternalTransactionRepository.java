package com.reconciliation.financial_reconciliation_engine.repository;

import com.reconciliation.financial_reconciliation_engine.domain.ExternalTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ExternalTransactionRepository
        extends JpaRepository<ExternalTransaction, Long> {

    Optional<ExternalTransaction> findByTransactionId(String transactionId);
}