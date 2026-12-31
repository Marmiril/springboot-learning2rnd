package com.angel.springbootlearning.persistence5.ex_55.exception;

import java.math.BigDecimal;

import com.angel.springbootlearning.persistence4.ex55.models.Category;

public class GameNotFound extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public GameNotFound(String       name) { super ("Game not found with name: "    + name)    ; }    
    public GameNotFound(Category category) { super ("No game found with category: " + category); }    
    public GameNotFound(BigDecimal  price) { super ("No game found with price: "    + price)   ; }    
    public GameNotFound(Integer     stock) { super ("Game not found with stock: "   + stock)   ; }
    
}
