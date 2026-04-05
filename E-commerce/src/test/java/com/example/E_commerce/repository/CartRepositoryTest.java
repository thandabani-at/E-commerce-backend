package com.example.E_commerce.repository;

import com.example.E_commerce.entity.Cart;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class CartRepositoryTest {

    @Autowired
    private CartRepository cartRepository;

    @Test
    void testFindByUserId() {

        Cart c1 = new Cart();
        c1.setUserId(1L);
        c1.setProductId(101L);
        c1.setQuantity(2);
        c1.setPrice(50000);

        Cart c2 = new Cart();
        c2.setUserId(1L);
        c2.setProductId(102L);
        c2.setQuantity(1);
        c2.setPrice(70000);

        cartRepository.save(c1);
        cartRepository.save(c2);

        List<Cart> cartList =
                cartRepository.findByUserId(1L);

        assertEquals(2, cartList.size());
    }

    @Test
    void testFindByUserIdAndProductId() {

        Cart cart = new Cart();
        cart.setUserId(2L);
        cart.setProductId(200L);
        cart.setQuantity(3);
        cart.setPrice(15000);

        cartRepository.save(cart);

        Cart found =
                cartRepository.findByUserIdAndProductId(
                        2L,
                        200L
                );

        assertNotNull(found);
        assertEquals(3, found.getQuantity());
    }
    @Test
    void testDeleteByUserId() {

        Cart cart = new Cart();
        cart.setUserId(5L);
        cart.setProductId(500L);
        cart.setQuantity(1);
        cart.setPrice(1000);

        cartRepository.save(cart);

        cartRepository.deleteByUserId(5L);

        List<Cart> list =
                cartRepository.findByUserId(5L);

        assertTrue(list.isEmpty());
    }
}