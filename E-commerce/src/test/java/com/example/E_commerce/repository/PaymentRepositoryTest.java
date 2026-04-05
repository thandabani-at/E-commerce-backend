package com.example.E_commerce.repository;

import com.example.E_commerce.entity.Payment;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class PaymentRepositoryTest {

    @Autowired
    private PaymentRepository paymentRepo;

    @Test
    @DisplayName("Save Payment Test")
    void savePaymentTest() {

        Payment payment = new Payment();
        payment.setOrderId(1L);
        payment.setAmount(500.0);
        payment.setStatus("CREATED");
        payment.setPaymentDate(LocalDateTime.now());

        Payment saved = paymentRepo.save(payment);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getStatus()).isEqualTo("CREATED");
    }
}