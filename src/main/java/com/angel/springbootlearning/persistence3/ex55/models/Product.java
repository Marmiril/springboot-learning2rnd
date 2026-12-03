
/*
 * Exercise 55 - Advanced Product Inventory Management
 * Purpose: Define a Product entity for advanced JPA queries,
 * sorting, pagination, dynamic filtering, and transactions.
 * URLs: http://localhost:8080/app/ex55/products (planned).
 */
 
package com.angel.springbootlearning.persistence3.ex55.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Table 
@Entity(name="product")
public class Product {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
}
