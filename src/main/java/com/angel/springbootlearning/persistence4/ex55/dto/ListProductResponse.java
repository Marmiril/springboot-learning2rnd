package com.angel.springbootlearning.persistence4.ex55.dto;

import java.util.List;

public record ListProductResponse(
    List<ProductResponse> products
) {}
