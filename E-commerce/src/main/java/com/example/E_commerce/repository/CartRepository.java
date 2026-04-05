package com.example.E_commerce.repository;

import com.example.E_commerce.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartRepository extends JpaRepository<Cart, Long> {


    List<Cart> findByUserId(Long userId);

    void  deleteByUserId(Long userId);

    Cart findByUserIdAndProductId(Long userId, Long productId);
}