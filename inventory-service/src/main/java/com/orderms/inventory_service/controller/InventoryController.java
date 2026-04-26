package com.orderms.inventory_service.controller;

import com.orderms.inventory_service.dto.ApiResponse;
import com.orderms.inventory_service.dto.InventoryRequest;
import com.orderms.inventory_service.entity.Inventory;
import com.orderms.inventory_service.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/check-and-reduce")
    public ApiResponse<Boolean> checkAndReduce(@RequestBody InventoryRequest request) {

        boolean result = inventoryService.checkAndReduceStock(request);

        return ApiResponse.<Boolean>builder()
                .success(true)
                .message("Stock validated and reduced successfully")
                .data(result)
                .timestamp(System.currentTimeMillis())
                .build();
    }

    @PostMapping("/add")
    public ApiResponse<Inventory> addStock(@RequestBody Inventory inventory) {

        Inventory saved = inventoryService.addStock(inventory);

        return ApiResponse.<Inventory>builder()
                .success(true)
                .message("Stock added successfully")
                .data(saved)
                .timestamp(System.currentTimeMillis())
                .build();
    }
}
