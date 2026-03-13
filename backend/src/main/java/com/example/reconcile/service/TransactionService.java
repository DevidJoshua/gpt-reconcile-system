package com.example.reconcile.service;

import com.example.reconcile.entity.TransactionRecord;
import com.example.reconcile.enums.SourceType;
import com.example.reconcile.repository.TransactionRecordRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TransactionService {
    private final TransactionRecordRepository repository;
    private final ReconciliationBatchService batchService;
    private final ObjectMapper objectMapper;

    public TransactionService(TransactionRecordRepository repository, ReconciliationBatchService batchService, ObjectMapper objectMapper) {
        this.repository = repository;
        this.batchService = batchService;
        this.objectMapper = objectMapper;
    }

    public List<TransactionRecord> saveTransactions(Long batchId, SourceType sourceType, List<Map<String, Object>> payloads) {
        List<TransactionRecord> items = new ArrayList<>();
        for (Map<String, Object> payload : payloads) {
            TransactionRecord record = new TransactionRecord();
            record.setBatch(batchService.get(batchId));
            record.setSourceType(sourceType);
            record.setPayload(payload);
            items.add(record);
        }
        return repository.saveAll(items);
    }

    public List<TransactionRecord> uploadFile(Long batchId, SourceType sourceType, MultipartFile file) throws IOException {
        String name = file.getOriginalFilename() == null ? "" : file.getOriginalFilename().toLowerCase();
        if (name.endsWith(".csv")) {
            return saveTransactions(batchId, sourceType, parseCsv(file));
        }
        return saveTransactions(batchId, sourceType, parseJson(file));
    }

    public List<Map<String, Object>> parseJson(MultipartFile file) throws IOException {
        return objectMapper.readValue(file.getInputStream(), new TypeReference<>() {});
    }

    public List<Map<String, Object>> parseCsv(MultipartFile file) throws IOException {
        try (CSVParser parser = CSVFormat.DEFAULT.builder().setHeader().setSkipHeaderRecord(true).build().parse(
                new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {
            List<Map<String, Object>> rows = new ArrayList<>();
            for (CSVRecord record : parser) {
                Map<String, Object> row = new HashMap<>();
                parser.getHeaderMap().keySet().forEach(h -> row.put(h, record.get(h)));
                rows.add(row);
            }
            return rows;
        }
    }

    public List<TransactionRecord> findByBatchAndSource(Long batchId, SourceType sourceType) {
        return repository.findByBatchIdAndSourceType(batchId, sourceType);
    }
}
