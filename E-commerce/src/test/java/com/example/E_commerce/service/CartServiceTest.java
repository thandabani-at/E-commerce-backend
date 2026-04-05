package com.example.E_commerce.service;

import com.example.E_commerce.dto.CartDTO;
import com.example.E_commerce.entity.Cart;
import com.example.E_commerce.entity.Product;
import com.example.E_commerce.repository.CartRepository;
import com.example.E_commerce.repository.ProductRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Optional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
class CartServiceTest {

    @InjectMocks
    private CartService cartService;

    @Mock
    private CartRepository cartRepository;

    @Mock
    private ProductRepository productRepository;

    private CartDTO dto;
    private Product product;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);

        dto = new CartDTO();
        dto.setUserId(1L);
        dto.setProductId(100L);
        dto.setQuantity(2);

        product = new Product();
        product.setId(100L);
        product.setPrice(50000);
    }
    @Test
    void testAddToCart_NewItem() {

        when(productRepository.findById(100L))
                .thenReturn(Optional.of(product));

        when(cartRepository
                .findByUserIdAndProductId(1L, 100L))
                .thenReturn(null);

        Cart saved = new Cart();
        saved.setId(1L);

        when(cartRepository.save(any(Cart.class)))
                .thenReturn(saved);

        Cart result = cartService.addToCart(dto);

        assertNotNull(result);
        verify(cartRepository, times(1))
                .save(any(Cart.class));
    }
    @Test
    void testAddToCart_ExistingItem() {

        Cart existing = new Cart();
        existing.setQuantity(1);

        when(productRepository.findById(100L))
                .thenReturn(Optional.of(product));

        when(cartRepository
                .findByUserIdAndProductId(1L, 100L))
                .thenReturn(existing);

        cartService.addToCart(dto);

        assertEquals(3, existing.getQuantity());
        verify(cartRepository).save(existing);
    }
    @Test
    void testGetUserCart() {

        when(cartRepository.findByUserId(1L))
                .thenReturn(List.of(new Cart()));

        List<Cart> list =
                cartService.getUserCart(1L);

        assertEquals(1, list.size());
    }
    @Test
    void testUpdateQuantity() {

        Cart cart = new Cart();
        cart.setId(1L);
        cart.setQuantity(1);

        when(cartRepository.findById(1L))
                .thenReturn(Optional.of(cart));

        when(cartRepository.save(cart))
                .thenReturn(cart);

        Cart updated =
                cartService.updateQuantity(1L, 5);

        assertEquals(5, updated.getQuantity());
    }
    @Test
    void testRemoveItem() {

        cartService.removeItem(1L);

        verify(cartRepository)
                .deleteById(1L);
    }
}