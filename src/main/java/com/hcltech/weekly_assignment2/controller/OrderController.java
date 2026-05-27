package com.hcltech.weekly_assignment2.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.*;

import com.hcltech.weekly_assignment2.dto.OrderDTO;
import com.hcltech.weekly_assignment2.model.Order;
import com.hcltech.weekly_assignment2.service.OrderService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired private OrderService service;

    // 1. Create Order
    @PostMapping
    public ResponseEntity<Order> create(@Valid @RequestBody OrderDTO dto) {
        return new ResponseEntity<>(service.createOrder(dto), HttpStatus.CREATED);
    }

    // 2. Get All Orders
    @GetMapping
    public List<Order> getAll() {
        return service.getAllOrders();
    }

    // 3. Get Order by ID
    @GetMapping("/{id}")
    public Order get(@PathVariable Long id) {
        return service.getOrder(id);
    }

    // 4. Update Order
    @PutMapping("/{id}")
    public Order update(@PathVariable Long id, @Valid @RequestBody OrderDTO dto) {
        return service.updateOrder(id, dto);
    }

    // 5. Delete Order
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteOrder(id);
        return "Deleted";
    }

    // 6. Get Orders by User
    @GetMapping("/user/{userId}")
    public List<Order> getByUser(@PathVariable Long userId) {
        return service.getAllOrders()
                      .stream()
                      .filter(o -> o.getUser().getId().equals(userId))
                      .toList();
    }

    // 7. Get Orders by Product
    @GetMapping("/product/{productId}")
    public List<Order> getByProduct(@PathVariable Long productId) {
        return service.getAllOrders()
                      .stream()
                      .filter(o -> o.getProduct().getId().equals(productId))
                      .toList();
    }
}