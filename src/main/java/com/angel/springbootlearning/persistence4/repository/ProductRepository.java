/*
 * Exercise 55 - Advanced Product Inventory Management
 * Purpose: Provide persistence and query operations for products.
 * URLs: None.
 */

package com.angel.springbootlearning.persistence4.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.angel.springbootlearning.persistence.ex52.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
    
}
