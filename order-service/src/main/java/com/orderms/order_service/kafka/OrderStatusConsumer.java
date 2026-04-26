package com.orderms.order_service.kafka;

import com.orderms.order_service.dto.OrderStatusEvent;
import com.orderms.order_service.entity.Order;
import com.orderms.order_service.entity.OrderStatus;
import com.orderms.order_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderStatusConsumer {

    private final OrderRepository orderRepository;

    @KafkaListener(topics = "order-status-events", groupId = "order-group")
    public void consume(OrderStatusEvent event) {

        Order order = orderRepository.findById(event.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(OrderStatus.valueOf(event.getStatus()));

        orderRepository.save(order);

        System.out.println("Order updated to: " + event.getStatus());
    }
}
