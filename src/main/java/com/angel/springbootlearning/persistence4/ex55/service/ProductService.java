/*
 * Exercise 55 - Advanced Product Inventory Management
 * Purpose: Manage product inventory and enforce business rules.
 * URLs: http://localhost:8080/app/ex55/products (planned).
 */

package com.angel.springbootlearning.persistence4.ex55.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.angel.springbootlearning.persistence4.ex55.dto.ProductRequest;
import com.angel.springbootlearning.persistence4.ex55.exception.InvalidProduct;
import com.angel.springbootlearning.persistence4.ex55.mapper.ProductMapper;
import com.angel.springbootlearning.persistence4.ex55.models.Category;
import com.angel.springbootlearning.persistence4.ex55.repository.ProductRepository;

@Service 
public class ProductService {

    private final ProductRepository repository;
    private final ProductMapper mapper;
    
    public ProductService(ProductRepository repository, ProductMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    ////////////// PRIVATE METHODS //////////////
    
    private void validateFields(Object value, String field) {
        if (value == null) { throw new InvalidProduct(field + " is required!"); }

        switch (field) {
            case "name", "sku" -> { if (!(value instanceof String text) || text.isBlank()) { throw new InvalidProduct("Invalid " + field); } }
            case "category" -> { if (!(value instanceof Category)) { throw new InvalidProduct("Invalid category!"); } }
            case "price" -> { if (!(value instanceof BigDecimal price) || price.signum() < 0) { throw new InvalidProduct("Invalid price!"); } }
            case "stock" -> { if (!(value instanceof Integer stock) || stock < 0) { throw new InvalidProduct("Invalid stock!"); } }
            default -> throw new IllegalArgumentException("Unknown field: " + field);
        }    
    }

    private void validateRequest(ProductRequest request) {
        if (request == null) { throw new InvalidProduct("Request cannot be empty!"); }
        validateFields(request.name(), "name");
        validateFields(request.sku(), "sku");
        validateFields(request.category(), "category");
        validateFields(request.price(), "price");
        validateFields(request.stock(), "stock");

    }
}