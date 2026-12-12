package com.reconciliation.financial_reconciliation_engine.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "reconciliation_result")
@Getter
@Setter
public class ReconciliationResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "transaction_id", nullable = false, unique = true)
    private String transactionId;

    @Column(name = "bank_amount")
    private BigDecimal bankAmount;

    @Column(name = "external_amount")
    private BigDecimal externalAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReconciliationStatus status;

    @Column(name = "reconciled_at", nullable = false)
    private LocalDateTime reconciledAt;
}