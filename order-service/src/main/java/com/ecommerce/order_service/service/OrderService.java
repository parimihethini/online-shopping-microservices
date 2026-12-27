package com.ecommerce.order_service.service;

import com.ecommerce.order_service.entity.Order;
import com.ecommerce.order_service.exception.OrderNotFoundException;
import com.ecommerce.order_service.messaging.OrderCreatedEvent;
import com.ecommerce.order_service.messaging.OrderEventPublisher;
import com.ecommerce.order_service.repository.OrderRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final OrderRepository repository;
    private final OrderEventPublisher eventPublisher;

    public OrderService(OrderRepository repository, OrderEventPublisher eventPublisher) {
        this.repository = repository;
        this.eventPublisher = eventPublisher;
    }

    public Order createOrder(Order order) {
        if (order.getStatus() == null || order.getStatus().isBlank()) {
            order.setStatus("CREATED");
        }
        Order saved = repository.save(order);
        eventPublisher.publishOrderCreated(new OrderCreatedEvent(
            saved.getId(),
            saved.getUserId(),
            saved.getProductId(),
            saved.getQuantity(),
            saved.getTotalPrice(),
            saved.getStatus()
        ));
        return saved;
    }

    public List<Order> getAllOrders() {
        return repository.findAll();
    }

    public Order getOrderById(Long id) {
        return repository.findById(id).orElseThrow(() -> new OrderNotFoundException(id));
    }

    public Order updateOrder(Long id, Order updated) {
        Order existing = getOrderById(id);
        existing.setUserId(updated.getUserId());
        existing.setProductId(updated.getProductId());
        existing.setQuantity(updated.getQuantity());
        existing.setTotalPrice(updated.getTotalPrice());
        existing.setStatus(updated.getStatus());
        return repository.save(existing);
    }

    public void deleteOrder(Long id) {
        Order existing = getOrderById(id);
        repository.delete(existing);
    }
}