package com.example.E_commerce.controller;

import com.example.E_commerce.dto.CartDTO;
import com.example.E_commerce.entity.Cart;
import com.example.E_commerce.service.CartService;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CartController.class)
class CartControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CartService cartService;

    @Autowired
    private ObjectMapper mapper;




    @Test
    void testAddToCart() throws Exception {

        CartDTO dto = new CartDTO();
        dto.setUserId(1L);
        dto.setProductId(100L);
        dto.setQuantity(2);

        Cart cart = new Cart();
        cart.setId(1L);

        Mockito.when(cartService.addToCart(
                        Mockito.any(CartDTO.class)))
                .thenReturn(cart);

        mockMvc.perform(post("/api/cart/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(dto)))
                .andExpect(status().isOk());
    }




    @Test
    void testViewCart() throws Exception {

        Mockito.when(cartService.getUserCart(1L))
                .thenReturn(List.of(new Cart()));

        mockMvc.perform(get("/api/cart/1"))
                .andExpect(status().isOk());
    }




    @Test
    void testUpdateQty() throws Exception {

        Cart cart = new Cart();
        cart.setId(1L);

        Mockito.when(
                        cartService.updateQuantity(1L, 5))
                .thenReturn(cart);

        mockMvc.perform(
                        put("/api/cart/update/1")
                                .param("quantity", "5"))
                .andExpect(status().isOk());
    }




    @Test
    void testRemoveItem() throws Exception {

        mockMvc.perform(
                        delete("/api/cart/remove/1"))
                .andExpect(status().isOk());
    }
}
