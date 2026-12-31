package com.angel.springbootlearning.persistence5.ex_55.dto;

import java.math.BigDecimal;

import com.angel.springbootlearning.persistence5.ex_55.Models.Platform;

public record GameRequest (
    String name,
    String developer, 
    Platform platform,
    Integer year,
    BigDecimal price
) {}
