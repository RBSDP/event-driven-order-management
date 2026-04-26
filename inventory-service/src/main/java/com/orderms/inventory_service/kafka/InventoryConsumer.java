package com.orderms.inventory_service.kafka;

import com.orderms.inventory_service.dto.InventoryRequest;
import com.orderms.inventory_service.dto.OrderEvent;
import com.orderms.inventory_service.dto.OrderStatusEvent;
import com.orderms.inventory_service.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InventoryConsumer {

    private final InventoryService inventoryService;
    private final InventoryProducer inventoryProducer;

    @KafkaListener(topics = "order-events", groupId = "inventory-group")
    public void consume(OrderEvent event) {

        try {
            inventoryService.checkAndReduceStock(
                    new InventoryRequest(event.getProductId(), event.getQuantity())
            );

            // SUCCESS
            inventoryProducer.sendStatusEvent(
                    new OrderStatusEvent(event.getOrderId(), "CONFIRMED")
            );

        } catch (Exception ex) {

            // FAILURE
            inventoryProducer.sendStatusEvent(
                    new OrderStatusEvent(event.getOrderId(), "FAILED")
            );
        }
    }
}