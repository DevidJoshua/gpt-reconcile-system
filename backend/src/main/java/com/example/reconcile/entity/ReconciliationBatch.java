package com.example.reconcile.entity;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "reconciliation_batch")
public class ReconciliationBatch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String batchName;

    @Column(nullable = false)
    private Instant createdAt = Instant.now();

    public Long getId() { return id; }
    public String getBatchName() { return batchName; }
    public void setBatchName(String batchName) { this.batchName = batchName; }
    public Instant getCreatedAt() { return createdAt; }
}
