package com.example.E_commerce.controller;

import com.example.E_commerce.service.PaymentService;
import com.razorpay.RazorpayException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin(origins = "http://localhost:3000")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;


    @PostMapping("/create/{orderId}")
    public String createPayment(
            @PathVariable Long orderId)
            throws RazorpayException {

        return paymentService
                .createPayment(orderId);
    }


    @PutMapping("/success/{orderId}")
    public String paymentSuccess(
            @PathVariable Long orderId,
            @RequestParam String paymentId) {

        return paymentService
                .paymentSuccess(orderId,
                        paymentId);
    }
}