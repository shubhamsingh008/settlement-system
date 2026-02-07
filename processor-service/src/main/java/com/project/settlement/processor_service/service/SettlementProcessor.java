package com.project.settlement.processor_service.service;

import com.project.settlement.processor_service.config.exception.KafkaException;
import com.project.settlement.processor_service.dto.Settlement;
import com.project.settlement.processor_service.dto.SettlementStatus;
import com.project.settlement.processor_service.repo.SettlementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SettlementProcessor {
    private final SettlementRepository repository;
    private final int MAX_SETTLEMENT_AMOUNT = 1000000;

    public void process(String settlementId) {

        Settlement settlement = repository
                .findById(settlementId)
                .orElseThrow(() ->
                        new KafkaException.RetryableProcessingException("Settlement not found: " + settlementId));

        if (settlement.getStatus() == SettlementStatus.PROCESSED || settlement.getStatus() == SettlementStatus.FAILED) {
            return;
        }

        if (settlement.getStatus() != SettlementStatus.INITIATED) {
            throw new KafkaException.NonRetryableProcessingException("Invalid settlement state: " + settlement.getStatus());
        }
        try {
            performSettlement(settlement);
            settlement.markCompleted();
            repository.save(settlement);
        } catch (KafkaException.RetryableProcessingException e) {
            throw e;
        } catch (Exception e) {
            settlement.markFailed();
            repository.save(settlement);
            throw new KafkaException.NonRetryableProcessingException("Settlement failed permanently: " + settlementId);
        }
    }

    /**
     * Executes the core settlement processing logic for a given settlement.
     *
     * This method represents the synchronous business workflow required to
     * finalize a settlement. It performs validation, applies business rules,
     * and simulates downstream processing. The method itself is intentionally
     * side-effect free with respect to persistence; callers are responsible for
     * updating settlement state and committing offsets.
     *
     * Processing semantics
     *   i. Happy path: Valid settlement data is processed successfully and
     *       the method returns normally.
     *   ii. Retryable failures: Transient conditions such as eventual
     *       consistency issues or temporary downstream failures result in a
     *       {RetryableProcessingException}. The caller is expected to
     *       re-attempt processing via Kafka retry semantics.
     *   iii. Non-retryable failures:</b> Irrecoverable business rule violations
     *       (e.g. invalid amount, exceeded limits) result in a
     *       {NonRetryableProcessingException}. Such failures should be
     *       routed to a dead-letter queue.
     *
     * Idempotency
     * This method assumes idempotency is enforced by the caller via settlement
     * state checks. Duplicate invocations for already completed or failed
     * settlements should be filtered before calling this method.
     *
     * Error handling contract
     * This method intentionally propagates exceptions rather than handling them
     * internally. Exception types are used as control signals by the Kafka listener
     * infrastructure to determine retry or dead-letter behavior.
     *
     * @param settlement the settlement to be processed; must be in {INITIATED}
     *                   state and contain valid business data
     * @throws: RetryableProcessingException if processing fails due to a transient
     *         condition that may succeed on a subsequent attempt
     * @throws: NonRetryableProcessingException if processing fails due to a permanent
     *         business rule violation or irrecoverable error
     */
    private void performSettlement(Settlement settlement) {

        // ---- Scenario A: Invalid business data (NON-retryable) ----
        if (settlement.getAmount() <= 0) {
            throw new KafkaException.NonRetryableProcessingException("Invalid settlement amount: " + settlement.getAmount());
        }

        if (settlement.getAmount() > MAX_SETTLEMENT_AMOUNT) {
            throw new KafkaException.NonRetryableProcessingException("Settlement amount exceeds limit: " + settlement.getAmount());
        }

        // ---- Scenario B: Simulated transient failure (RETRYABLE) ----
        // This simulates flaky downstream dependencies
        if (shouldSimulateTransientFailure(settlement)) {
            throw new KafkaException.RetryableProcessingException("Transient failure while processing settlement: " + settlement.getId());
        }

        // ---- Scenario C: Happy path ----
        // Simulate processing delay / work
        simulateWork();
    }

    private boolean shouldSimulateTransientFailure(Settlement settlement) {
        // Deterministic retry simulation
        return settlement.getId().hashCode() % 5 == 0;
    }

    private void simulateWork() {
        try {
            //Simulate I/O Process
            Thread.sleep(50);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new KafkaException.RetryableProcessingException("Processing interrupted");
        }
    }

}

