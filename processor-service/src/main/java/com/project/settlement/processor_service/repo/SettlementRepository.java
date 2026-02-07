package com.project.settlement.processor_service.repo;

import com.project.settlement.processor_service.dto.Settlement;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface SettlementRepository
        extends MongoRepository<Settlement, String> {

    Optional<Settlement> findById(String settlementId);
}
