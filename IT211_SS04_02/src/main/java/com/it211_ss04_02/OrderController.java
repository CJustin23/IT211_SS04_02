package com.it211_ss04_02;

import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    @PostMapping
    public Order createOrder(@RequestBody Order order){

        Order newOrder = Order.builder()
                .id(1L)
                .orderId(UUID.randomUUID().toString())
                .customerName(order.getCustomerName())
                .address(order.getAddress())
                .productId(order.getProductId())
                .quantity(order.getQuantity())
                .build();

        return newOrder;
    }
}