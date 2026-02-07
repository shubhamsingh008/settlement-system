package com.project.settlement.api_service.repo;

import com.project.settlement.api_service.dto.Settlement;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SettlementRepository extends MongoRepository<Settlement, String> {
}