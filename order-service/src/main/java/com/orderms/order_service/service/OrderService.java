package com.orderms.order_service.service;


import com.orderms.order_service.client.InventoryClient;
import com.orderms.order_service.dto.CreateOrderRequest;
import com.orderms.order_service.dto.OrderEvent;
import com.orderms.order_service.entity.Order;
import com.orderms.order_service.entity.OrderStatus;
import com.orderms.order_service.exception.InventoryServiceException;
import com.orderms.order_service.kafka.OrderProducer;
import com.orderms.order_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderProducer orderProducer;

    public Order createOrder(CreateOrderRequest request) {

        // Step 1: Save order with CREATED status
        Order order = Order.builder()
                .userId(request.getUserId())
                .productId(request.getProductId())
                .quantity(request.getQuantity())
                .status(OrderStatus.CREATED)
                .build();

        order = orderRepository.save(order);

        // Step 2: Publish event to Kafka
        OrderEvent event = new OrderEvent(
                order.getId(),
                order.getProductId(),
                order.getQuantity()
        );

        orderProducer.sendOrderEvent(event);

        // Step 3: Return order (status still CREATED)
        return order;
    }

    public Order getOrder(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }
}