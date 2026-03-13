package com.example.reconcile.repository;

import com.example.reconcile.entity.ReconciliationRule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReconciliationRuleRepository extends JpaRepository<ReconciliationRule, Long> {
    List<ReconciliationRule> findByBatchId(Long batchId);
}
