/*
 * Exercise 55 - Advanced Product Inventory Management
 * Purpose: Convert product entities and DTOs.
 * URLs: None.
 */

package com.angel.springbootlearning.persistence4.ex55.mapper;

import java.util.Locale;

import org.springframework.stereotype.Component;

import com.angel.springbootlearning.persistence4.ex55.dto.ProductDataResponse;
import com.angel.springbootlearning.persistence4.ex55.dto.ProductRequest;
import com.angel.springbootlearning.persistence4.ex55.models.Product;

@Component 
public class ProductMapper {
    
    public Product toModel(ProductRequest request) {
        return new Product(
            request.name().trim(),
            request.sku().trim().toUpperCase(Locale.ROOT),
            request.category(),
            request.price(),
            request.stock()
        );
    }

    public ProductDataResponse toResponse(Product product) {
        return new ProductDataResponse(
            product.getId(),
            product.getName(),
            product.getSku(),
            product.getCategory(),
            product.getPrice(),
            product.getStock()
        );
    }


}
