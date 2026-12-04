package com.angel.springbootlearning.persistence4.ex55.dto;

import java.math.BigDecimal;

import com.angel.springbootlearning.persistence4.ex55.models.Category;


public interface ProductFields {
    String name();
    String sku();
    Category category();
    BigDecimal price();
    Integer stock();
}
