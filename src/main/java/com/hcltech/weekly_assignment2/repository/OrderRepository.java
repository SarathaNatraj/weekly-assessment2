package com.hcltech.weekly_assignment2.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hcltech.weekly_assignment2.model.Order;
import com.hcltech.weekly_assignment2.model.User;

public interface OrderRepository extends JpaRepository<Order, Long>{

}

