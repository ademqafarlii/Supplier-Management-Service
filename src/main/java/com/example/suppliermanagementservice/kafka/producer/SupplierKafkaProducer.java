package com.example.suppliermanagementservice.kafka.producer;

import com.example.suppliermanagementservice.kafka.event.SupplierEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Slf4j
@Service
@RequiredArgsConstructor
public class SupplierKafkaProducer {

    private final KafkaTemplate<String, SupplierEvent> kafkaTemplate;

    public void publish(String topic, SupplierEvent event) {
        CompletableFuture<SendResult<String, SupplierEvent>> future =
                kafkaTemplate.send(topic, String.valueOf(event.getSupplierId()), event);

        future.whenComplete((result, ex) -> {
            if (ex != null) {
                log.error("Failed to publish event [{}] to topic [{}]: {}", event.getEventType(), topic, ex.getMessage());
            } else {
                log.info("Published event [{}] to topic [{}] at offset [{}]",
                        event.getEventType(), topic,
                        result.getRecordMetadata().offset());
            }
        });
    }
}
