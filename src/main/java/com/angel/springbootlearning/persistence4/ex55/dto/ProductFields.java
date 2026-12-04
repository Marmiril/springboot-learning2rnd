package com.angel.springbootlearning.persistence4.ex55.dto;

import java.math.BigDecimal;
import java.util.Locale.Category;

public interface ProductFields {
    String name() 
    String sku();
    Category category();
    BigDecimal price();
    Integer stock();
}
