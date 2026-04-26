package com.orderms.order_service.client;



import com.orderms.order_service.dto.ApiResponse;
import com.orderms.order_service.exception.InventoryServiceException;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import org.springframework.web.client.RestClientException;

import java.util.Map;

@Component
public class InventoryClient {

    private final RestTemplate restTemplate = new RestTemplate();

    public boolean checkAndReduceStock(Long productId, Integer quantity) {

        String url = "http://localhost:8082/inventory/check-and-reduce";

        Map<String, Object> request = Map.of(
                "productId", productId,
                "quantity", quantity
        );

        try {
            ApiResponse<?> response = restTemplate.postForObject(url, request, ApiResponse.class);

            if (response != null && response.isSuccess()) {
                return true;
            } else {
                return false;
            }

        } catch (RestClientException ex) {
            throw new InventoryServiceException("Inventory service unavailable");
        }
    }
}