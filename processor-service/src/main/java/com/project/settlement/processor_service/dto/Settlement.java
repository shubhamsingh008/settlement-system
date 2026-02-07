package com.project.settlement.processor_service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.UUID;

@Document(collection = "settlements")
@Getter
@AllArgsConstructor
@Builder
public class Settlement {
    @Id
    private String id;
    private String accountId;
    private double amount;
    private SettlementStatus status;
    private Instant createdAt;
    private Instant updatedAt;

    public Settlement(String accountId, double amount) {
        this.id = UUID.randomUUID().toString();
        this.accountId = accountId;
        this.amount = amount;
        this.status = SettlementStatus.INITIATED;
        this.createdAt = Instant.now();
        this.updatedAt = Instant.now();
    }

    public void markCompleted() {
        this.status = SettlementStatus.PROCESSED;
    }
    public void markFailed() {
        this.status = SettlementStatus.FAILED;
    }
}
