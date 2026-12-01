package com.MicroServicePractice.ecom_inventory_service.services;

import com.MicroServicePractice.ecom_inventory_service.model.Inventory;
import com.MicroServicePractice.ecom_inventory_service.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class inventoryService {
    @Autowired
    InventoryRepository inventoryRepository;

    public String addProduct(Inventory inventory) {
        inventoryRepository.save(inventory);
        return "Product Added";
    }

    public Inventory checkStocks(Long pid) {
        Optional<Inventory> inv = inventoryRepository.findById(pid);
        return inv.get();
    }
}
