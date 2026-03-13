package com.example.reconcile.entity;

import com.example.reconcile.enums.ReconciliationStatus;
import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "reconciliation_result")
public class ReconciliationResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "batch_id")
    private ReconciliationBatch batch;

    @ManyToOne
    @JoinColumn(name = "bank_transaction_id")
    private TransactionRecord bankTransaction;

    @ManyToOne
    @JoinColumn(name = "payment_transaction_id")
    private TransactionRecord paymentTransaction;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReconciliationStatus status;

    private String reason;

    @Column(nullable = false)
    private Instant createdAt = Instant.now();

    public Long getId() { return id; }
    public ReconciliationBatch getBatch() { return batch; }
    public void setBatch(ReconciliationBatch batch) { this.batch = batch; }
    public TransactionRecord getBankTransaction() { return bankTransaction; }
    public void setBankTransaction(TransactionRecord bankTransaction) { this.bankTransaction = bankTransaction; }
    public TransactionRecord getPaymentTransaction() { return paymentTransaction; }
    public void setPaymentTransaction(TransactionRecord paymentTransaction) { this.paymentTransaction = paymentTransaction; }
    public ReconciliationStatus getStatus() { return status; }
    public void setStatus(ReconciliationStatus status) { this.status = status; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public Instant getCreatedAt() { return createdAt; }
}
