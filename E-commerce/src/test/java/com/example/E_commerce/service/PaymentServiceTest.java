package com.example.E_commerce.service;

import com.example.E_commerce.entity.Order;
import com.example.E_commerce.entity.Payment;
import com.example.E_commerce.repository.OrderRepository;
import com.example.E_commerce.repository.PaymentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaymentServiceTest {

    @InjectMocks
    private PaymentService paymentService;

    @Mock
    private OrderRepository orderRepo;

    @Mock
    private PaymentRepository paymentRepo;

    // ✅ Payment Success Test
    @Test
    void paymentSuccessTest() {

        Order order = new Order();
        order.setId(1L);
        order.setStatus("PENDING");
        order.setTotalAmount(1000);

        Payment payment = new Payment();
        payment.setId(10L);
        payment.setOrderId(1L);
        payment.setStatus("CREATED");

        when(orderRepo.findById(1L))
                .thenReturn(Optional.of(order));

        when(paymentRepo.findAll())
                .thenReturn(java.util.List.of(payment));

        String result =
                paymentService.paymentSuccess(
                        1L,
                        "razorpay123"
                );

        assertThat(result)
                .isEqualTo("Payment Successful");

        assertThat(order.getStatus())
                .isEqualTo("PAID");

        assertThat(payment.getStatus())
                .isEqualTo("PAID");

        verify(orderRepo).save(order);
        verify(paymentRepo).save(payment);
    }
}