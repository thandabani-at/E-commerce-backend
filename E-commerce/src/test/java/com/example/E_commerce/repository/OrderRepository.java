package com.example.E_commerce.repository;

import com.example.E_commerce.entity.Order;
import com.example.E_commerce.entity.Address;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class OrderRepositoryTest {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private AddressRepository addressRepository;

    @Test
    void testFindByUserId() {

        Address address = new Address();
        address.setFullName("Test User");
        address.setCity("Chennai");
        address.setMobile("9999999999");
        address.setStreet("Street");
        address.setState("TN");
        address.setPincode("600001");
        address.setCountry("India");

        addressRepository.save(address);

        Order order = new Order();
        order.setUserId(1L);
        order.setAddress(address);
        order.setStatus("PLACED");

        orderRepository.save(order);

        List<Order> list =
                orderRepository.findByUserId(1L);

        assertEquals(1, list.size());
    }
}