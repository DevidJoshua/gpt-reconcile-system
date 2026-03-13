package com.example.reconcile.repository;

import com.example.reconcile.entity.ReconciliationResult;
import com.example.reconcile.enums.ReconciliationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReconciliationResultRepository extends JpaRepository<ReconciliationResult, Long> {
    List<ReconciliationResult> findByBatchId(Long batchId);
    void deleteByBatchId(Long batchId);
    List<ReconciliationResult> findByBatchIdAndStatus(Long batchId, ReconciliationStatus status);
}
