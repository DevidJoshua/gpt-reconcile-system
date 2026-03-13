package com.example.reconcile.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateBatchRequest(@NotBlank String batchName) {
}
