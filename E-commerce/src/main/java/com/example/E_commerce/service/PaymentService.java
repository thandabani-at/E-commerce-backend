package com.example.E_commerce.service;

import com.example.E_commerce.entity.Order;
import com.example.E_commerce.entity.Payment;
import com.example.E_commerce.repository.OrderRepository;
import com.example.E_commerce.repository.PaymentRepository;
import com.razorpay.*;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PaymentService {

    @Value("${razorpay.key}")
    private String key;

    @Value("${razorpay.secret}")
    private String secret;

    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private PaymentRepository paymentRepo;


    public String createPayment(Long orderId)
            throws RazorpayException {

        Order order = orderRepo.findById(orderId)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));

        RazorpayClient client =
                new RazorpayClient(key, secret);

        JSONObject options = new JSONObject();

        options.put("amount",
                order.getTotalAmount() * 100); // paise
        options.put("currency", "INR");
        options.put("receipt",
                "order_rcptid_" + orderId);

        com.razorpay.Order razorpayOrder =
                client.orders.create(options);


        Payment payment = new Payment();

        payment.setOrderId(orderId);
        payment.setAmount(order.getTotalAmount());
        payment.setRazorpayOrderId(
                razorpayOrder.get("id"));
        payment.setStatus("CREATED");
        payment.setPaymentDate(
                LocalDateTime.now());

        paymentRepo.save(payment);

        return razorpayOrder.toString();
    }

    public String paymentSuccess(
            Long orderId,
            String razorpayPaymentId) {

        Order order = orderRepo.findById(orderId)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));

        order.setStatus("PAID");
        orderRepo.save(order);

        Payment payment =
                paymentRepo.findAll()
                        .stream()
                        .filter(p ->
                                p.getOrderId()
                                        .equals(orderId))
                        .findFirst()
                        .orElseThrow(() ->
                                new RuntimeException("Payment not found"));

        payment.setStatus("PAID");
        payment.setRazorpayPaymentId(
                razorpayPaymentId);
        payment.setPaymentDate(
                LocalDateTime.now());

        paymentRepo.save(payment);

        return "Payment Successful";
    }
}