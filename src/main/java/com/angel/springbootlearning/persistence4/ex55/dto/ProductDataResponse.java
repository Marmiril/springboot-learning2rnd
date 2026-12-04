package com.angel.springbootlearning.persistence4.ex55.dto;

import java.math.BigDecimal;

import com.angel.springbootlearning.persistence4.ex55.models.Category;

public record ProductDataResponse(
    Long id,
    String name,
    String sku,
    Category category,
    BigDecimal price,
    Integer stock
) {}
