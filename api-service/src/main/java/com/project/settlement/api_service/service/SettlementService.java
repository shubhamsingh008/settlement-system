package com.project.settlement.api_service.service;

import com.project.settlement.api_service.dto.Settlement;
import com.project.settlement.api_service.repo.SettlementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SettlementService {

    private static final String TOPIC = "settlement-events";
    private final SettlementRepository repository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    public String createSettlement(String accountId, double amount) {
        Settlement settlement = new Settlement(accountId, amount);
        repository.save(settlement);
        kafkaTemplate.send(TOPIC, settlement.getId());
        return settlement.getId();
    }
}
