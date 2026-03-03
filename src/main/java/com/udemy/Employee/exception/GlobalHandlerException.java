package com.udemy.Employee.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalHandlerException {
    @ExceptionHandler
    public ResponseEntity<ErrorResponse> handleEmployeeNotFound(EmployeeNotFoundException exception){
        return  new ResponseEntity<>(new ErrorResponse(exception.getMessage(), HttpStatus.NOT_FOUND.value(),System.currentTimeMillis()),HttpStatus.NOT_FOUND);
    }
}
