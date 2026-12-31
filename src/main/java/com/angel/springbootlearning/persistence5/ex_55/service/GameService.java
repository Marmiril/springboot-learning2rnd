package com.angel.springbootlearning.persistence5.ex_55.service;

import org.springframework.stereotype.Service;

import com.angel.springbootlearning.persistence5.ex_55.Models.VideoGame;
import com.angel.springbootlearning.persistence5.ex_55.dto.GameRequest;
import com.angel.springbootlearning.persistence5.ex_55.dto.GameResponse;
import com.angel.springbootlearning.persistence5.ex_55.exception.DuplicateGame;
import com.angel.springbootlearning.persistence5.ex_55.mapper.GameMapper;
import com.angel.springbootlearning.persistence5.ex_55.repository.GameRepository;

@Service
public class GameService {
    private final GameRepository repository;
    private final GameMapper mapper;

    public GameService(GameRepository repository, GameMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public GameResponse createGame(GameRequest request)     {
        if (repository.existsByNameIgnoreCaseAndPlatform(
            request.name().trim(),
            request.platform())) {
            throw new DuplicateGame("Game already exists!");
        }

        VideoGame game = repository.save(mapper.toModel(request));
        return new GameResponse(
            mapper.toResponse(game),
            "Game created successfully!"
        );
    }




}
