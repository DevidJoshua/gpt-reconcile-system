package com.example.reconcile.repository;

import com.example.reconcile.entity.TransactionRecord;
import com.example.reconcile.enums.SourceType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRecordRepository extends JpaRepository<TransactionRecord, Long> {
    List<TransactionRecord> findByBatchIdAndSourceType(Long batchId, SourceType sourceType);
}
