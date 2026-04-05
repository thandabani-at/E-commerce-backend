package com.example.E_commerce.controller;

import com.example.E_commerce.entity.Order;
import com.example.E_commerce.entity.OrderItem;
import com.example.E_commerce.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:3000")
public class OrderController {

    @Autowired
    private OrderService orderService;


    @PostMapping("/place/{userId}/{addressId}")
    public Map<String, Long> placeOrderWithAddress(
            @PathVariable Long userId,
            @PathVariable Long addressId) {

        Long orderId = orderService.placeOrder(userId, addressId);
        return Map.of("orderId", orderId);
    }


    @GetMapping("/{orderId}")
    public Order getOrderById(@PathVariable Long orderId) {
        return orderService.getOrderById(orderId);
    }


    @GetMapping("/my/{userId}")
    public List<Order> myOrders(@PathVariable Long userId) {
        return orderService.getMyOrders(userId);
    }


    @GetMapping("/items/{orderId}")
    public List<OrderItem> getItems(@PathVariable Long orderId) {
        return orderService.getOrderItems(orderId);
    }


    @GetMapping("/all")
    public List<Order> allOrders() {
        return orderService.getAllOrders();
    }


    @PutMapping("/status/{orderId}")
    public String updateStatus(
            @PathVariable Long orderId,
            @RequestParam String status) {

        return orderService.updateStatus(orderId, status);
    }
}