package com.orderms.inventory_service.dto;


import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderStatusEvent {
    private Long orderId;
    private String status;
}