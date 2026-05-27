package com.hcltech.weekly_assignment2.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.*;

import com.hcltech.weekly_assignment2.dto.OrderDTO;
import com.hcltech.weekly_assignment2.exception.ResourceNotFoundException;
import com.hcltech.weekly_assignment2.model.Order;
import com.hcltech.weekly_assignment2.model.Product;
import com.hcltech.weekly_assignment2.model.User;
import com.hcltech.weekly_assignment2.repository.*;

@Service
public class OrderService {

    @Autowired private UserRepository userRepo;
    @Autowired private ProductRepository productRepo;
    @Autowired private OrderRepository orderRepo;

    public Order createOrder(OrderDTO dto) {
        User user = userRepo.findById(dto.getUserId())
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Product product = productRepo.findById(dto.getProductId())
            .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        Order order = new Order();
        order.setUser(user);
        order.setProduct(product);
        order.setQuantity(dto.getQuantity());

        return orderRepo.save(order);
    }

    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }

    public Order getOrder(Long id) {
        return orderRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Order not found"));
    }

    public Order updateOrder(Long id, OrderDTO dto) {
        Order order = getOrder(id);
        order.setQuantity(dto.getQuantity());
        return orderRepo.save(order);
    }

    public void deleteOrder(Long id) {
        orderRepo.deleteById(id);
    }
}