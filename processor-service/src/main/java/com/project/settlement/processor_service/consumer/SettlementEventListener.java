package com.project.settlement.processor_service.consumer;

import com.project.settlement.processor_service.service.SettlementProcessor;
import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SettlementEventListener {

    private final SettlementProcessor settlementProcessor;

    @KafkaListener(
            topics = "settlement-events",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void onMessage(ConsumerRecord<String, String> record, Acknowledgment acknowledgment) {
        settlementProcessor.process(record.value());
        acknowledgment.acknowledge();
    }
}

