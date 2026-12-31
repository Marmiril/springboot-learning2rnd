package com.angel.springbootlearning.persistence5.ex_55.exception;

public class DuplicateGame extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public DuplicateGame(String message) { super(message); }
    
}
