package com.reconciliation.financial_reconciliation_engine.batch;

import com.reconciliation.financial_reconciliation_engine.domain.BankTransaction;
import com.reconciliation.financial_reconciliation_engine.domain.ReconciliationResult;
import org.springframework.batch.core.listener.SkipListener;
import org.springframework.stereotype.Component;

@Component
public class ReconciliationSkipListener
        implements SkipListener<BankTransaction, ReconciliationResult> {

    @Override
    public void onSkipInRead(Throwable t) {
        System.err.println("Read skip: " + t.getMessage());
    }

    @Override
    public void onSkipInProcess(BankTransaction item, Throwable t) {
        System.err.println(
                "Process skip: " +
                        item.getTransactionId() +
                        " - " +
                        t.getMessage()
        );
    }

    @Override
    public void onSkipInWrite(ReconciliationResult item, Throwable t) {
        System.err.println(
                "Write skip: " +
                        item.getTransactionId() +
                        " - " +
                        t.getMessage()
        );
    }
}