package com.example.E_commerce.service;

import com.example.E_commerce.entity.*;
import com.example.E_commerce.repository.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OrderServiceTest {

    @InjectMocks
    private OrderService orderService;

    @Mock
    private CartRepository cartRepo;

    @Mock
    private AddressRepository addressRepo;

    @Mock
    private OrderRepository orderRepo;

    @Mock
    private OrderItemRepository orderItemRepo;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }


    @Test
    void testPlaceOrder() {

        Cart cart = new Cart();
        cart.setProductId(1L);
        cart.setQuantity(2);
        cart.setPrice(100);

        when(cartRepo.findByUserId(1L))
                .thenReturn(List.of(cart));

        Address address = new Address();
        address.setId(10L);

        when(addressRepo.findById(10L))
                .thenReturn(Optional.of(address));

        Order saved = new Order();
        saved.setId(99L);

        when(orderRepo.save(any(Order.class)))
                .thenReturn(saved);

        Long orderId =
                orderService.placeOrder(1L, 10L);

        assertEquals(99L, orderId);
        verify(cartRepo).deleteAll(anyList());
    }


    @Test
    void testGetOrderById() {

        Order order = new Order();
        order.setId(1L);

        when(orderRepo.findById(1L))
                .thenReturn(Optional.of(order));

        Order result =
                orderService.getOrderById(1L);

        assertNotNull(result);
    }


    @Test
    void testGetMyOrders() {

        when(orderRepo.findByUserId(1L))
                .thenReturn(List.of(new Order()));

        assertEquals(1,
                orderService.getMyOrders(1L).size());
    }


    @Test
    void testGetOrderItems() {

        when(orderItemRepo.findByOrderId(1L))
                .thenReturn(List.of(new OrderItem()));

        assertEquals(1,
                orderService.getOrderItems(1L).size());
    }


    @Test
    void testUpdateStatus() {

        Order order = new Order();
        order.setId(1L);

        when(orderRepo.findById(1L))
                .thenReturn(Optional.of(order));

        String res =
                orderService.updateStatus(1L, "SHIPPED");

        assertEquals("Order Status Updated", res);
    }
}