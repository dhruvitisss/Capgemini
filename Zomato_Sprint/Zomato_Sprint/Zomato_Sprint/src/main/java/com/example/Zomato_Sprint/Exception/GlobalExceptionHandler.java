package com.example.Zomato_Sprint.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> handleResourceNotFound(ResourceNotFoundException rf){
        return new ResponseEntity<>(rf.getMessage(), HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(NoAuthority.class)
    public ResponseEntity<String> handleNoAuthority(NoAuthority rf){
        return new ResponseEntity<>(rf.getMessage(), HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGeneralException(Exception e){
        return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
    }
}