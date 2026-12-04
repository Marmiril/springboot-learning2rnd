package com.angel.springbootlearning.persistence4.ex55.exception;

public class DuplicateProduct extends RuntimeException{
    private static final long serialVersionUID = 1L;
    public DuplicateProduct(String message) { super (message); }
    
}
