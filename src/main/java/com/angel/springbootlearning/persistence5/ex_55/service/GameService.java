package com.angel.springbootlearning.persistence5.ex_55.service;

import org.springframework.stereotype.Service;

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

    


}
