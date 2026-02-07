package com.project.settlement.api_service.controller;

import com.project.settlement.api_service.service.SettlementService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@Tag(name = "Settlement Posting")
@RequestMapping("/settlements")
public class SettlementController {
    private final SettlementService settlementService;

    @PostMapping
    public ResponseEntity<Map<String, String>> createSettlement(
            @RequestParam @NotBlank String accountId,
            @RequestParam @Positive double amount) {

        String settlementId = settlementService.createSettlement(accountId, amount);
        return ResponseEntity.accepted()
                .body(Map.of("settlementId", settlementId));
    }
}