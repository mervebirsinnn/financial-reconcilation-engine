package com.reconciliation.financial_reconciliation_engine.repository;

import com.reconciliation.financial_reconciliation_engine.domain.ReconciliationResult;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReconciliationResultRepository
        extends JpaRepository<ReconciliationResult, Long> {
}