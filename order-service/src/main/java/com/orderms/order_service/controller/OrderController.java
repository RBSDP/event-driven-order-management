package com.orderms.order_service.controller;


import com.orderms.order_service.dto.ApiResponse;
import com.orderms.order_service.dto.CreateOrderRequest;
import com.orderms.order_service.entity.Order;
import com.orderms.order_service.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ApiResponse<Order> createOrder(@RequestBody CreateOrderRequest request) {
        Order order = orderService.createOrder(request);
        return ApiResponse.<Order>builder()
                .success(true)
                .message("Order processed")
                .data(order)
                .timestamp(System.currentTimeMillis())
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<Order> getOrder(@PathVariable Long id) {
        Order order = orderService.getOrder(id);
        return ApiResponse.<Order>builder()
                .success(true)
                .message("Order fetched")
                .data(order)
                .build();
    }
}
