package com.MicroServicePractice.ecom_inventory_service.controller;

import com.MicroServicePractice.ecom_inventory_service.model.Inventory;
import com.MicroServicePractice.ecom_inventory_service.services.inventoryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
public class inventoryController {
    private final inventoryService inventoryService;

    public inventoryController(inventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @GetMapping("/{pid}")
    public Inventory checkInventory(@PathVariable Long pid){
        //System.out.println("Checking inventory : " + pid);
        return inventoryService.checkStocks(pid);
    }

    @PostMapping
    public String addProduct(@RequestBody Inventory inventory){
        return inventoryService.addProduct(inventory);
    }
}
