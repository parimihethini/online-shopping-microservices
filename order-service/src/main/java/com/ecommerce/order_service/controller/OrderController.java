package com.ecommerce.order_service.controller;
import com.ecommerce.order_service.entity.Order;
import com.ecommerce.order_service.service.OrderService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService service;
    public OrderController(OrderService service) {
        this.service = service;
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Order create(@Valid @RequestBody Order order) { return service.createOrder(order); }
    @GetMapping
    public List<Order> getAll() { return service.getAllOrders(); }
    @GetMapping("/{id}")
    public Order getById(@PathVariable Long id) { return service.getOrderById(id); }
    @PutMapping("/{id}")
    public Order update(@PathVariable Long id, @Valid @RequestBody Order order) { return service.updateOrder(id, order); }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.deleteOrder(id); }
}