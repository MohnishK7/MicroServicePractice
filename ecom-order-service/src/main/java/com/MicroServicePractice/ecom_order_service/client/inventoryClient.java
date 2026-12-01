package com.MicroServicePractice.ecom_order_service.client;

import com.MicroServicePractice.ecom_order_service.dto.Inventory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "inventory-service", url = "http://localhost:8081")
public interface inventoryClient {
    @GetMapping("/inventory/{pid}")
    Inventory getInventory(@PathVariable Long pid);
}
