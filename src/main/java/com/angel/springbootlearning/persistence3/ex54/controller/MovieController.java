package com.angel.springbootlearning.persistence3.ex54.controller;

import java.math.BigDecimal;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.angel.springbootlearning.persistence3.ex54.dto.ListMovieResponse;
import com.angel.springbootlearning.persistence3.ex54.dto.MovieResponse;
import com.angel.springbootlearning.persistence3.ex54.mapper.MovieMapper;
import com.angel.springbootlearning.persistence3.ex54.service.MovieService;

@RestController 
@RequestMapping("/app/ex54/movies") 
public class MovieController {

    private final MovieService service;
    private final MovieMapper mapper;
    
    public MovieController(MovieService service, MovieMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }
    
    // Get all movies
    @GetMapping 
    public ResponseEntity<ListMovieResponse> searchMovies(
        @RequestParam(required=false) String name,
        @RequestParam(required=false) String director,
        @RequestParam(required=false) Integer year,
        @RequestParam(required=false) Integer stock,
        @RequestParam(required=false) BigDecimal value,
        @RequestParam(required=false) Integer minYear,
        @RequestParam(required=false) Integer maxYear,
        @RequestParam(required=false) BigDecimal minValue,
        @RequestParam(required=false) BigDecimal maxValue        
    ) {
        return ResponseEntity.ok(service.searchMovies(name, director, year, stock, value, minYear, maxYear, minValue, maxValue));
    }

    @GetMapping
    public ResponseEntity<MovieResponse> getMovieById(Long id) { return ResponseEntity.ok(service.getMovieById(id)); }

    


}
