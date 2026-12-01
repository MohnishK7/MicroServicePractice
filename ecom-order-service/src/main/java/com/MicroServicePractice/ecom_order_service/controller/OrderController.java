package com.MicroServicePractice.ecom_order_service.controller;

import com.MicroServicePractice.ecom_order_service.services.OrderService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/{pid}")
    public String placeOrder(@PathVariable Long pid){
        return orderService.placeOrder(pid);
    }
}
