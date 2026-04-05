package com.example.E_commerce.repository;

import com.example.E_commerce.entity.OrderItem;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class OrderItemRepositoryTest {

    @Autowired
    private OrderItemRepository repo;

    @Test
    void testFindByOrderId() {

        OrderItem item = new OrderItem();
        item.setOrderId(10L);
        item.setProductId(1L);
        item.setQuantity(2);
        item.setPrice(500);

        repo.save(item);

        List<OrderItem> list =
                repo.findByOrderId(10L);

        assertEquals(1, list.size());
    }
}