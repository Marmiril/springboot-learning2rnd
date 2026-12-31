package com.angel.springbootlearning.persistence5.ex_55.mapper;

import org.springframework.stereotype.Component;

import com.angel.springbootlearning.persistence5.ex_55.Models.VideoGame;
import com.angel.springbootlearning.persistence5.ex_55.dto.GameDataResponse;
import com.angel.springbootlearning.persistence5.ex_55.dto.GameRequest;
import com.angel.springbootlearning.persistence5.ex_55.dto.GameResponse;

@Component
public class GameMapper {

    public VideoGame toModel(GameRequest request) {
        return new VideoGame(
            request.name().trim(),
            request.developer().trim(),
            request.platform(),
            request.year(),
            request.price()
        );
    }    

    public GameDataResponse toResponse(VideoGame game) {
        return new GameDataResponse(
            game.getId(),
            game.getName(),
            game.getDeveloper(),
            game.getPlatform(),
            game.getYear(),
            game.getPrice()
        );
    }
}
