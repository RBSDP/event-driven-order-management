package com.orderms.inventory_service.service;

import com.orderms.inventory_service.dto.InventoryRequest;
import com.orderms.inventory_service.entity.Inventory;
import com.orderms.inventory_service.exception.InsufficientStockException;
import com.orderms.inventory_service.exception.InventoryNotFoundException;
import com.orderms.inventory_service.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    public boolean checkAndReduceStock(InventoryRequest request) {

        Inventory inventory = inventoryRepository.findById(request.getProductId())
                .orElseThrow(() -> new InventoryNotFoundException("Product not found"));

        if (inventory.getQuantity() < request.getQuantity()) {
            throw new InsufficientStockException("Not enough stock available");
        }

        inventory.setQuantity(inventory.getQuantity() - request.getQuantity());
        inventoryRepository.save(inventory);

        return true;
    }

    public Inventory addStock(Inventory inventory) {
        return inventoryRepository.save(inventory);
    }
}