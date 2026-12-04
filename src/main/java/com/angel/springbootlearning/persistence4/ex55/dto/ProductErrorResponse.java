package com.angel.springbootlearning.persistence4.ex55.dto;

public record ProductErrorResponse(
    int status,
    String message
) {}
