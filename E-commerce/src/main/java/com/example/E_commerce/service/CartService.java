package com.example.E_commerce.service;

import com.example.E_commerce.dto.CartDTO;
import com.example.E_commerce.entity.Cart;
import com.example.E_commerce.entity.Product;
import com.example.E_commerce.repository.CartRepository;
import com.example.E_commerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepo;

    @Autowired
    private ProductRepository productRepo;


    public Cart addToCart(CartDTO dto) {

        Product product = productRepo.findById(dto.getProductId())
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));


        Cart existing =
                cartRepo.findByUserIdAndProductId(
                        dto.getUserId(),
                        dto.getProductId()
                );

        if (existing != null) {


            existing.setQuantity(
                    existing.getQuantity() + dto.getQuantity()
            );

            return cartRepo.save(existing);
        }


        Cart cart = new Cart();
        cart.setUserId(dto.getUserId());
        cart.setProductId(product.getId());
        cart.setQuantity(dto.getQuantity());
        cart.setPrice(product.getPrice());

        return cartRepo.save(cart);
    }


    public List<Cart> getUserCart(Long userId) {
        return cartRepo.findByUserId(userId);
    }


    public Cart updateQuantity(Long cartId, int quantity) {

        Cart cart = cartRepo.findById(cartId)
                .orElseThrow(() ->
                        new RuntimeException("Cart item not found"));

        cart.setQuantity(quantity);
        return cartRepo.save(cart);
    }


    public void removeItem(Long cartId) {
        cartRepo.deleteById(cartId);
    }


    public void clearCart(Long userId) {
        cartRepo.deleteByUserId(userId);
    }
}