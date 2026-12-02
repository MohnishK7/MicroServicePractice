
package com.MicroServicePractice.ecom_order_service.services;

import com.MicroServicePractice.ecom_order_service.client.inventoryClient;
import com.MicroServicePractice.ecom_order_service.dto.Inventory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {

    private final RestTemplate restTemplate;
    private final RestClient restClient;
    private final inventoryClient inventoryClient;

    public OrderService(RestTemplate restTemplate, RestClient restClient, inventoryClient inventoryClient) {
        this.restTemplate = restTemplate;
        this.restClient = restClient;
        this.inventoryClient = inventoryClient;
    }

    public String placeOrder(Long pid) {

        // Call inventory service to check stock
//        String response = restClient.get()
//                .uri("http://localhost:8081/inventory/{pid}", pid)
//                .retrieve()
//                .body(String.class);

//        ResponseEntity<Inventory> entity = restClient.get()
//                .uri("http://localhost:8081/inventory/{pid}", pid)
//                .retrieve()
//                .toEntity(Inventory.class);
        //System.out.println(entity.getStatusCode());

        Inventory inventory = inventoryClient.getInventory(pid);

        //updateInventory(entity.getBody());
        updateInventory(inventory);

        return inventory.getQuantity() > 0
                ? "Order Placed successfully"
                : "Product OUT OF STOCK";
    }

    private void updateInventory(Inventory inventory) {
        inventory.setQuantity(inventory.getQuantity() - 1);
        restClient.post()
                .uri("http://localhost:8081/inventory")
                .body(inventory)
                .retrieve()
                .toBodilessEntity();
    }
}

/**
 * isMyEfforts are :- current 100% ?
 * i feel like it's not 60%
 * */