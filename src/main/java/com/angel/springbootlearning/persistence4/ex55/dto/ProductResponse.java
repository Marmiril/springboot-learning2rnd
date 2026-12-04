package com.angel.springbootlearning.persistence4.ex55.dto;

public record ProductResponse(
    ProductDataResponse product,
    String message
) {}
