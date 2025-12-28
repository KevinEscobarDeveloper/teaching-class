package com.curso.springboot.blog_app.controller;

import com.curso.springboot.blog_app.dto.UserDto;
import com.curso.springboot.blog_app.model.User;
import com.curso.springboot.blog_app.services.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@AllArgsConstructor
public class UserController {
    private UserService userService;

    @GetMapping("/user/{id}")
    public ResponseEntity<UserDto> getUser(@PathVariable Long id) {
        log.info("Buscando al usuario con id: {} ", id);
        UserDto userDto = userService.getUser(id);
        return new ResponseEntity<>(userDto, HttpStatus.OK);
    }

    @PostMapping("/user")
    public ResponseEntity<Void> saveUser(@Valid @RequestBody UserDto userDto) {
        userService.saveUser(userDto);
        return new ResponseEntity<>(null, HttpStatus.CREATED);
    }
}
