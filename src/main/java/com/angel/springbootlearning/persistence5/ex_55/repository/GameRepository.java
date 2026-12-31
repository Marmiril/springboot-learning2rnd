package com.angel.springbootlearning.persistence5.ex_55.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.angel.springbootlearning.persistence5.ex_55.Models.Platform;
import com.angel.springbootlearning.persistence5.ex_55.Models.VideoGame;

public interface GameRepository extends
    JpaRepository<VideoGame, Long>,
    JpaSpecificationExecutor<VideoGame> {

    boolean existsByNameIgnoreCaseAndPlatform(String name, Platform platform);
        
    
}
