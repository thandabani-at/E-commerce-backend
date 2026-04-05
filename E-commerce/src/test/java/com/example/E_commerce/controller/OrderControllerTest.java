package com.example.E_commerce.controller;

import com.example.E_commerce.entity.Order;
import com.example.E_commerce.entity.OrderItem;
import com.example.E_commerce.service.OrderService;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.*;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
@AutoConfigureMockMvc(addFilters = false)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private OrderService orderService;




    @Test
    void testPlaceOrder() throws Exception {

        Mockito.when(
                        orderService.placeOrder(1L, 10L))
                .thenReturn(99L);

        mockMvc.perform(
                        post("/api/orders/place/1/10"))
                .andExpect(status().isOk());
    }




    @Test
    void testGetOrderById() throws Exception {

        Mockito.when(orderService.getOrderById(1L))
                .thenReturn(new Order());

        mockMvc.perform(get("/api/orders/1"))
                .andExpect(status().isOk());
    }




    @Test
    void testMyOrders() throws Exception {

        Mockito.when(orderService.getMyOrders(1L))
                .thenReturn(List.of(new Order()));

        mockMvc.perform(get("/api/orders/my/1"))
                .andExpect(status().isOk());
    }




    @Test
    void testOrderItems() throws Exception {

        Mockito.when(orderService.getOrderItems(1L))
                .thenReturn(List.of(new OrderItem()));

        mockMvc.perform(get("/api/orders/items/1"))
                .andExpect(status().isOk());
    }

    @Test
    void testAllOrders() throws Exception {

        Mockito.when(orderService.getAllOrders())
                .thenReturn(List.of(new Order()));

        mockMvc.perform(get("/api/orders/all"))
                .andExpect(status().isOk());
    }
    @Test
    void testUpdateStatus() throws Exception {

        Mockito.when(
                        orderService.updateStatus(1L, "SHIPPED"))
                .thenReturn("Order Status Updated");

        mockMvc.perform(
                        put("/api/orders/status/1")
                                .param("status", "SHIPPED"))
                .andExpect(status().isOk());
    }
}