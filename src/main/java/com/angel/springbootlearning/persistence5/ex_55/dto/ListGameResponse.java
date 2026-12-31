package com.angel.springbootlearning.persistence5.ex_55.dto;

import java.util.List;

public record ListGameResponse(
    List<GameResponse> games
) {}
