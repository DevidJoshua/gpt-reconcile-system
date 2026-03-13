package com.example.reconcile.repository;

import com.example.reconcile.entity.ReconciliationBatch;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReconciliationBatchRepository extends JpaRepository<ReconciliationBatch, Long> {
}
