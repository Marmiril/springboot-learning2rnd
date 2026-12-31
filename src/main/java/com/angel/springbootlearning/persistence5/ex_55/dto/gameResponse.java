package com.angel.springbootlearning.persistence5.ex_55.dto;

public record GameResponse (
    GameDataResponse game,
    String message
) {}
