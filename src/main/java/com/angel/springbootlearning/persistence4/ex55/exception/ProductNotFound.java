package com.angel.springbootlearning.persistence4.ex55.exception;

import java.math.BigDecimal;

import com.angel.springbootlearning.persistence4.ex55.models.Category;

public class ProductNotFound extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public ProductNotFound(Long id)           { super ("Product not found with id: " + id); }
    public ProductNotFound(String name)       { super ("Product not found with name: " + name); }
    public ProductNotFound(Category category) { super ("Product not found with category: " + category); }
    public ProductNotFound(BigDecimal price)  { super ("Product not found with price: " + price); }
    public ProductNotFound(Integer stock)     { super ("Product not found with stock: " + stock); }
}
