package com.angel.springbootlearning.persistence4.ex55.dto;

import java.math.BigDecimal;

import com.angel.springbootlearning.persistence4.ex55.models.Category;

public record InventoryStatisticsResponse( 
    Category category,
    Long productCount,
    Long totalStock,
    BigDecimal totalValue 
) {}
