package com.angel.springbootlearning.persistence3.ex54.controller;

import java.math.BigDecimal;

import org.apache.catalina.connector.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient.ResponseSpec;

import com.angel.springbootlearning.persistence3.ex54.dto.ListMovieResponse;
import com.angel.springbootlearning.persistence3.ex54.dto.MovieRequest;
import com.angel.springbootlearning.persistence3.ex54.dto.MovieResponse;
import com.angel.springbootlearning.persistence3.ex54.dto.MovieUpdate;
import com.angel.springbootlearning.persistence3.ex54.mapper.MovieMapper;
import com.angel.springbootlearning.persistence3.ex54.service.MovieService;

@RestController 
@RequestMapping("/app/ex54/movies") 
public class MovieController {

    private final MovieService service;    
    public MovieController(MovieService service) { this.service = service; }
    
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

    @GetMapping("/{id}")
    public ResponseEntity<MovieResponse> getMovieById(@PathVariable Long id) { return ResponseEntity.ok(service.getMovieById(id)); }

    @GetMapping("by-name/{name}")
    public ResponseEntity<ListMovieResponse> getMoviesByName(@PathVariable String name) { return ResponseEntity.ok(service.getMovieByName(name)); }

    @GetMapping("/by-director/{director}") 
    public ResponseEntity<ListMovieResponse> getMoviesByDirector(@PathVariable String director) { return ResponseEntity.ok(service.getMoviesByDirector(director)); }

    @GetMapping("{name}/{director}")
    public ResponseEntity<MovieResponse> getMovieByNameAndDirector(@PathVariable String name, @PathVariable String director) { return ResponseEntity.ok(service.getMovieByNameAndDirector(name, director)); }

    @GetMapping("/by-year/{year}")
    public ResponseEntity<ListMovieResponse> getMoviesByYear(@PathVariable Integer year) { return ResponseEntity.ok(service.getByYear(year)); }

    @GetMapping("/year/between/{minYear}/{maxYear}")
    public ResponseEntity<ListMovieResponse> getMoviesByBetweenYears(@PathVariable Integer minYear, @PathVariable Integer maxYear) { return ResponseEntity.ok(service.getByYearBetween(minYear, maxYear)); }

    @GetMapping("/by-stock/{stock}")
    public ResponseEntity<ListMovieResponse> getMoviesByStock(@PathVariable Integer stock) { return ResponseEntity.ok(service.getByStock(stock)); }

    @GetMapping("/stock/between/{minStock}/{maxStock}")
    public ResponseEntity<ListMovieResponse> getMoviesByStockBetween(@PathVariable Integer minStock, @PathVariable Integer maxStock) { return ResponseEntity.ok(service.getByStockBetween(minStock, maxStock)); }

    @GetMapping("/by-value/{value}")
    public ResponseEntity<ListMovieResponse> getMoviesByValue(@PathVariable BigDecimal value) { return ResponseEntity.ok(service.getByValue(value)); }

    @GetMapping("value/between/{minValue}/{maxValue}")
    public ResponseEntity<ListMovieResponse> getMoviesByValueBetween(@PathVariable BigDecimal minValue, @PathVariable BigDecimal maxValue) { return ResponseEntity.ok(service.getByValueBetween(minValue, maxValue)); }

    @PostMapping
    public ResponseEntity<MovieResponse> createMovie(@RequestBody MovieRequest request) { return ResponseEntity.ok(service.createMovie(request)); }

    @PutMapping("/{id}")
    public ResponseEntity<MovieResponse> updateMovie(@PathVariable Long id, @RequestBody MovieUpdate request) { return ResponseEntity.ok(service.updateMovie(id, request)); }
    
    @PatchMapping("/{id}")
    public ResponseEntity<MovieResponse> patchMovie(@PathVariable Long id, @RequestBody MovieUpdate request) { return ResponseEntity.ok(service.patchMovie(id, request)); }

    @DeleteMapping("/by-id/{id}")
    public ResponseEntity<MovieResponse> deleteMovieById(@PathVariable Long id) { return ResponseEntity.ok(service.deleteById(id)); }

    @DeleteMapping("/by-name/{name}")
    public ResponseEntity<ListMovieResponse> deleteMoviesByName(@PathVariable String name) { return ResponseEntity.ok(service.deleteByName(name)); }

    @DeleteMapping("/{name}/{director}")
    public ResponseEntity<MovieResponse> deleteMovieByNameAndDirector(@PathVariable String name, @PathVariable String director) { return ResponseEntity.ok(service.deleteByNameAndDirector(name, director)); }

    @DeleteMapping("/by-director/{director}")
    public ResponseEntity<ListMovieResponse> deleteMovieByDirector(@PathVariable String director) { return ResponseEntity.ok(service.deleteByDirector(director)); }

    @DeleteMapping("/by-year/{year}")
    public ResponseEntity<ListMovieResponse> deleteMovieByYear(@PathVariable Integer year) { return ResponseEntity.ok(service.deleteByYear(year)); }

    @DeleteMapping("/year/between/{minYear}/{maxYear}")
    public ResponseEntity<ListMovieResponse> deleteMoviesByYearBetween(@PathVariable Integer minYear, @PathVariable Integer maxYear) { return ResponseEntity.ok(service.deleteByYearRange(minYear, maxYear)); }

    @DeleteMapping("/by-stock/{stock}")
    public ResponseEntity<ListMovieResponse> deleteMovieByStock(@PathVariable Integer stock) { return ResponseEntity.ok(service.deleteByStock(stock)); }

    @DeleteMapping("/stock/between/{minStock}/{maxStock}")
    public ResponseEntity<ListMovieResponse> deleteMoviesByStockBetween (@PathVariable Integer minStock, @PathVariable Integer maxStock) { return ResponseEntity.ok(service.deleteByStockRange(minStock, maxStock));}

    @DeleteMapping("/by-value/{value}")
    public ResponseEntity<ListMovieResponse> deleteMovieByValue(@PathVariable BigDecimal value) { return ResponseEntity.ok(service.deleteByValue(value)); }

    @DeleteMapping("/value/between/{minValue}/{maxValue}")
    public ResponseEntity<ListMovieResponse> deleteMoviesByValueRange(@PathVariable BigDecimal minValue, @PathVariable BigDecimal maxValue) { return ResponseEntity.ok(service.deleteByValueRange(minValue, maxValue)); }
}


