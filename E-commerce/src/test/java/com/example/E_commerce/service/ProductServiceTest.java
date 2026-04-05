package com.example.E_commerce.service;

import com.example.E_commerce.entity.Product;
import com.example.E_commerce.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(SpringExtension.class)
class ProductServiceTest {

    @InjectMocks
    private ProductService productService;

    @Mock
    private ProductRepository productRepository;


    @Test
    void testAddProductWithImage() throws Exception {

        Product product = new Product();
        product.setName("iPhone");
        product.setPrice(50000);

        MockMultipartFile file =
                new MockMultipartFile(
                        "image",
                        "iphone.jpg",
                        "image/jpeg",
                        "dummy-image".getBytes()
                );

        when(productRepository.save(any(Product.class)))
                .thenAnswer(i -> i.getArguments()[0]);

        Product saved =
                productService.addProductWithImage(product, file);

        assertNotNull(saved.getImageUrl());
        verify(productRepository, times(1))
                .save(any(Product.class));
    }


    @Test
    void testGetAllProducts() {

        when(productRepository.findAll())
                .thenReturn(List.of(new Product(), new Product()));

        List<Product> list =
                productService.getAllProducts();

        assertEquals(2, list.size());
    }


    @Test
    void testGetProductById() {

        Product product = new Product();
        product.setId(1L);

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        Product found =
                productService.getProductById(1L);

        assertNotNull(found);
    }


    @Test
    void testUpdateProductWithImage() throws Exception {

        Product existing = new Product();
        existing.setId(1L);
        existing.setName("Old");

        Product newProduct = new Product();
        newProduct.setName("New");

        MockMultipartFile file =
                new MockMultipartFile(
                        "image",
                        "new.jpg",
                        "image/jpeg",
                        "img".getBytes()
                );

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(existing));

        when(productRepository.save(any(Product.class)))
                .thenAnswer(i -> i.getArguments()[0]);

        Product updated =
                productService.updateProductWithImage(
                        1L, newProduct, file);

        assertEquals("New", updated.getName());
    }


    @Test
    void testDeleteProduct() {

        doNothing().when(productRepository)
                .deleteById(1L);

        productService.deleteProduct(1L);

        verify(productRepository, times(1))
                .deleteById(1L);
    }
}