/*
 * Exercise 55 - Advanced Product Inventory Management
 * Purpose: Define the incoming product data.
 * URLs: http://localhost:8080/app/ex55/products (planned).
 */

package com.angel.springbootlearning.persistence4.ex55.dto;

import java.math.BigDecimal;

import com.angel.springbootlearning.persistence4.ex55.models.Category;

public record ProductRequest (
    String name,
    String sku,
    Category category,
    BigDecimal price,
    Integer stock 
) implements ProductFields {}
