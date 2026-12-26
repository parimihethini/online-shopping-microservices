package com.ecommerce.order_service.service;

import com.ecommerce.order_service.client.PaymentClient;
import com.ecommerce.order_service.entity.Order;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.stereotype.Service;

@Service
public class PaymentIntegrationService {

    private final PaymentClient paymentClient;

    public PaymentIntegrationService(PaymentClient paymentClient) {
        this.paymentClient = paymentClient;
    }

    @CircuitBreaker(name = "paymentService", fallbackMethod = "paymentFallback")
    @Retry(name = "paymentService")
    public String resolveStatusAfterPayment(Order order) {
        paymentClient.createPayment(new PaymentClient.PaymentRequest(
            order.getId(),
            order.getUserId(),
            order.getTotalPrice(),
            "CARD",
            "PENDING"
        ));
        return "CONFIRMED";
    }

    private String paymentFallback(Order order, Throwable ex) {
        return "PAYMENT_PENDING";
    }
}