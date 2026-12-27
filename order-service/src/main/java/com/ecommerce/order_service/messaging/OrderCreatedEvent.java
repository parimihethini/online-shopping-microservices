package com.ecommerce.order_service.messaging;

import java.math.BigDecimal;

public record OrderCreatedEvent(
    Long orderId,
    Long userId,
    Long productId,
    Integer quantity,
    BigDecimal totalPrice,
    String status
) {}