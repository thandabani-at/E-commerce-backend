package com.example.E_commerce.repository;

import com.example.E_commerce.entity.Product;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;


    @Test
    @DisplayName("Save Product Test")
    void testSaveProduct() {

        Product product = new Product();
        product.setName("iPhone 15");
        product.setDescription("Apple Mobile");
        product.setPrice(80000);
        product.setStock(10);
        product.setImageUrl("/uploads/iphone.jpg");

        Product saved =
                productRepository.save(product);

        assertNotNull(saved.getId());
        assertEquals("iPhone 15", saved.getName());
    }


    @Test
    @DisplayName("Find All Products Test")
    void testFindAllProducts() {

        Product p1 = new Product();
        p1.setName("Samsung");

        Product p2 = new Product();
        p2.setName("Vivo");

        productRepository.save(p1);
        productRepository.save(p2);

        List<Product> list =
                productRepository.findAll();

        assertEquals(2, list.size());
    }


    @Test
    @DisplayName("Find Product By Id Test")
    void testFindById() {

        Product product = new Product();
        product.setName("OnePlus");

        Product saved =
                productRepository.save(product);

        Optional<Product> found =
                productRepository.findById(saved.getId());

        assertTrue(found.isPresent());
        assertEquals("OnePlus", found.get().getName());
    }


    @Test
    @DisplayName("Delete Product Test")
    void testDeleteProduct() {

        Product product = new Product();
        product.setName("Realme");

        Product saved =
                productRepository.save(product);

        productRepository.deleteById(saved.getId());

        Optional<Product> deleted =
                productRepository.findById(saved.getId());

        assertFalse(deleted.isPresent());
    }
}