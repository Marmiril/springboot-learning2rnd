package com.angel.springbootlearning.persistence5.ex_55.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.angel.springbootlearning.persistence5.ex_55.dto.GameErrorResponse;

@RestControllerAdvice(basePackages="com.angel.springbootlearning.persistence5.ex_55")
public class GlobalHandler_55 {

    @ExceptionHandler(InvalidGame.class)
    public ResponseEntity<GameErrorResponse> handleInvalidGame(InvalidGame exception) {
        return buildError(HttpStatus.BAD_REQUEST, exception.getMessage());
    }

    @ExceptionHandler(GameNotFound.class)
    public ResponseEntity<GameErrorResponse> handleGameNotFound(GameNotFound exception) {
        return buildError(HttpStatus.NOT_FOUND, exception.getMessage());
    }
    @ExceptionHandler(DuplicateGame.class)
    public ResponseEntity<GameErrorResponse> handleDuplicateGame(DuplicateGame exception) {
        return buildError(HttpStatus.CONFLICT, exception.getMessage());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
        public ResponseEntity<GameErrorResponse>handleInvalidJson(HttpMessageNotReadableException exception) {
            return buildError(HttpStatus.BAD_REQUEST, exception.getMessage()); 
        }


    private ResponseEntity<GameErrorResponse> buildError(HttpStatus status, String message) {
        GameErrorResponse response = new GameErrorResponse(status.value(), message);
        return ResponseEntity.status(status).body(response);
    }
    
}
