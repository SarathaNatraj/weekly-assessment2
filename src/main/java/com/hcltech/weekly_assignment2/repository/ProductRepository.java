package com.hcltech.weekly_assignment2.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hcltech.weekly_assignment2.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{

}
