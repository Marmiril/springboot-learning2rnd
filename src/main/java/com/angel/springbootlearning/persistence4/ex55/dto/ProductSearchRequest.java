package com.angel.springbootlearning.persistence4.ex55.dto;

import java.math.BigDecimal;

import org.springframework.data.domain.Sort;

import com.angel.springbootlearning.persistence4.ex55.models.Category;

public record ProductSearchRequest(
    Category category,
    String name, 
    BigDecimal minPrice,
    BigDecimal maxPrice,
    Integer minStock,
    Integer maxStock,
    String sortBy,
    Sort.Direction direction
) {}
