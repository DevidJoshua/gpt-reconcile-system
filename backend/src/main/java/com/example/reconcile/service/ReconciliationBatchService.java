package com.example.reconcile.service;

import com.example.reconcile.dto.CreateBatchRequest;
import com.example.reconcile.entity.ReconciliationBatch;
import com.example.reconcile.repository.ReconciliationBatchRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReconciliationBatchService {
    private final ReconciliationBatchRepository repository;

    public ReconciliationBatchService(ReconciliationBatchRepository repository) {
        this.repository = repository;
    }

    public ReconciliationBatch create(CreateBatchRequest request) {
        ReconciliationBatch batch = new ReconciliationBatch();
        batch.setBatchName(request.batchName());
        return repository.save(batch);
    }

    public ReconciliationBatch get(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Batch not found"));
    }

    public List<ReconciliationBatch> list() {
        return repository.findAll();
    }
}
