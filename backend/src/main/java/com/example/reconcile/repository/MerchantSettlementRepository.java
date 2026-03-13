package com.example.reconcile.repository;

import com.example.reconcile.entity.MerchantSettlement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MerchantSettlementRepository extends JpaRepository<MerchantSettlement, Long> {
    List<MerchantSettlement> findByBatchId(Long batchId);
    void deleteByBatchId(Long batchId);
}
