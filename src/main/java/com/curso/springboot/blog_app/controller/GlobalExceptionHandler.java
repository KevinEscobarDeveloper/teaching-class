package com.curso.springboot.blog_app.controller;

import com.curso.springboot.blog_app.dto.UserDto;
import com.curso.springboot.blog_app.dto.exceptions.GenericExceptionDto;
import com.curso.springboot.blog_app.exceptions.UserNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<GenericExceptionDto> handleUserNotFoundException(UserNotFoundException ex) {
        return new ResponseEntity<>(GenericExceptionDto.builder()
                .description(ex.getMessage())
                .code(404).build(), HttpStatus.NOT_FOUND);
    }
}
