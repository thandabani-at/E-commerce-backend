package com.example.E_commerce.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long orderId;

    private String razorpayOrderId;

    private String razorpayPaymentId;

    private String status;

    private double amount;

    private LocalDateTime paymentDate;
}