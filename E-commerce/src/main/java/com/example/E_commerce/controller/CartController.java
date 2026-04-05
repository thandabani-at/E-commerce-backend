package com.example.E_commerce.controller;

import com.example.E_commerce.dto.CartDTO;
import com.example.E_commerce.entity.Cart;
import com.example.E_commerce.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "http://localhost:3000")
public class CartController {

    @Autowired
    private CartService cartService;


    @PostMapping("/add")
    public Cart addToCart(@RequestBody CartDTO dto) {
        return cartService.addToCart(dto);
    }


    @GetMapping("/{userId}")
    public List<Cart> viewCart(
            @PathVariable Long userId) {

        return cartService.getUserCart(userId);
    }


    @PutMapping("/update/{cartId}")
    public Cart updateQty(
            @PathVariable Long cartId,
            @RequestParam int quantity) {

        return cartService.updateQuantity(
                cartId,
                quantity
        );
    }


    @DeleteMapping("/remove/{cartId}")
    public String removeItem(
            @PathVariable Long cartId) {

        cartService.removeItem(cartId);
        return "Item removed";
    }
}