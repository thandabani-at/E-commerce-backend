package com.example.E_commerce.controller;

import com.example.E_commerce.entity.Product;
import com.example.E_commerce.service.ProductService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.*;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    ObjectMapper mapper = new ObjectMapper();


    @Test
    void testAddProduct() throws Exception {

        Product product = new Product();
        product.setId(1L);
        product.setName("iPhone");

        Mockito.when(
                productService.addProductWithImage(
                        Mockito.any(),
                        Mockito.any()
                )
        ).thenReturn(product);

        MockMultipartFile image =
                new MockMultipartFile(
                        "image",
                        "iphone.jpg",
                        "image/jpeg",
                        "img".getBytes()
                );

        MockMultipartFile json =
                new MockMultipartFile(
                        "product",
                        "",
                        "application/json",
                        mapper.writeValueAsBytes(product)
                );

        mockMvc.perform(
                        multipart("/api/products/add")
                                .file(image)
                                .file(json)
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name")
                        .value("iPhone"));
    }


    @Test
    void testGetAllProducts() throws Exception {

        Mockito.when(productService.getAllProducts())
                .thenReturn(List.of(new Product(), new Product()));

        mockMvc.perform(get("/api/products/all"))
                .andExpect(status().isOk());
    }


    @Test
    void testGetProductById() throws Exception {

        Product product = new Product();
        product.setId(1L);

        Mockito.when(
                        productService.getProductById(1L))
                .thenReturn(product);

        mockMvc.perform(get("/api/products/1"))
                .andExpect(status().isOk());
    }


    @Test
    void testDeleteProduct() throws Exception {

        mockMvc.perform(
                        delete("/api/products/delete/1"))
                .andExpect(status().isOk());
    }
}