package com.ecommerce.order_service.client;

import java.math.BigDecimal;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "PAYMENT-SERVICE")
public interface PaymentClient {

    record PaymentRequest(
        Long orderId,
        Long userId,
        BigDecimal amount,
        String paymentMethod,
        String status
    ) {}

    record PaymentResponse(
        Long id,
        Long orderId,
        Long userId,
        BigDecimal amount,
        String paymentMethod,
        String status
    ) {}

    @PostMapping("/api/payments")
    PaymentResponse createPayment(@RequestBody PaymentRequest request);
}