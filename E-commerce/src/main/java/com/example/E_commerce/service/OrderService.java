package com.example.E_commerce.service;

import com.example.E_commerce.entity.*;
import com.example.E_commerce.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private CartRepository cartRepo;

    @Autowired
    private AddressRepository addressRepo;

    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private OrderItemRepository orderItemRepo;


    public Long placeOrder(Long userId, Long addressId) {

        List<Cart> cartItems = cartRepo.findByUserId(userId);

        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart is empty");
        }

        Address address = addressRepo.findById(addressId)
                .orElseThrow(() -> new RuntimeException("Address not found"));

        double total = 0;
        for (Cart c : cartItems) {
            total += c.getPrice() * c.getQuantity();
        }

        Order order = new Order();
        order.setUserId(userId);
        order.setAddress(address);
        order.setTotalAmount(total);
        order.setStatus("PLACED");
        order.setOrderDate(LocalDateTime.now());

        Order savedOrder = orderRepo.save(order);


        for (Cart c : cartItems) {
            OrderItem item = new OrderItem();
            item.setOrderId(savedOrder.getId());
            item.setProductId(c.getProductId());
            item.setQuantity(c.getQuantity());
            item.setPrice(c.getPrice());
            orderItemRepo.save(item);
        }


        cartRepo.deleteAll(cartItems);

        return savedOrder.getId();
    }


    public Order getOrderById(Long orderId) {
        return orderRepo.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }


    public List<Order> getMyOrders(Long userId) {
        return orderRepo.findByUserId(userId);
    }

    public List<OrderItem> getOrderItems(Long orderId) {
        return orderItemRepo.findByOrderId(orderId);
    }

    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }


    public String updateStatus(Long orderId, String status) {
        Order order = orderRepo.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status);
        orderRepo.save(order);
        return "Order Status Updated";
    }
}