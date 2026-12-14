package com.reconciliation.financial_reconciliation_engine.batch;

import com.reconciliation.financial_reconciliation_engine.domain.*;
import com.reconciliation.financial_reconciliation_engine.exception.InvalidTransactionException;
import com.reconciliation.financial_reconciliation_engine.repository.ExternalTransactionRepository;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Component
public class ReconciliationProcessor
        implements ItemProcessor<BankTransaction, ReconciliationResult> {

    private final ExternalTransactionRepository externalRepository;

    public ReconciliationProcessor(
            ExternalTransactionRepository externalRepository) {
        this.externalRepository = externalRepository;
    }

    @Override
    public ReconciliationResult process(BankTransaction bank) {

        if (bank.getTransactionId() == null || bank.getAmount() == null ||bank.getAmount().compareTo(BigDecimal.ZERO) < 0) {
            throw new InvalidTransactionException(
                    "Invalid bank transaction: " + bank.getId());
        }

        var external =
                externalRepository.findByTransactionId(bank.getTransactionId());

        ReconciliationResult result = new ReconciliationResult();

        result.setTransactionId(bank.getTransactionId());
        result.setBankAmount(bank.getAmount());
        result.setReconciledAt(LocalDateTime.now());

        if (external.isEmpty()) {
            result.setStatus(ReconciliationStatus.MISSING_EXTERNAL);
            return result;
        }

        var ext = external.get();

        result.setExternalAmount(ext.getAmount());

        if (!bank.getCurrency().equals(ext.getCurrency())) {
            result.setStatus(ReconciliationStatus.CURRENCY_MISMATCH);
        } else if (bank.getAmount().compareTo(ext.getAmount()) != 0) {
            result.setStatus(ReconciliationStatus.AMOUNT_MISMATCH);
        } else {
            result.setStatus(ReconciliationStatus.MATCHED);
        }

        return result;
    }
}