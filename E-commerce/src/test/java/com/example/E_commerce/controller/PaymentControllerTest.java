package com.example.E_commerce.controller;

import com.example.E_commerce.service.PaymentService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PaymentController.class)
class PaymentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private PaymentService paymentService;


    @Test
    void paymentSuccessApiTest() throws Exception {

        Mockito.when(
                        paymentService.paymentSuccess(
                                1L,
                                "pay123"))
                .thenReturn("Payment Successful");

        mockMvc.perform(
                        put("/api/payment/success/1")
                                .param("paymentId",
                                        "pay123")
                )
                .andExpect(status().isOk())
                .andExpect(content()
                        .string("Payment Successful"));
    }
}