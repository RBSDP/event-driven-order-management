package com.orderms.inventory_service.kafka;


import com.orderms.inventory_service.dto.OrderStatusEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InventoryProducer {

    private final KafkaTemplate<String, OrderStatusEvent> kafkaTemplate;

    private static final String TOPIC = "order-status-events";

    public void sendStatusEvent(OrderStatusEvent event) {
        kafkaTemplate.send(TOPIC, event);
    }
}