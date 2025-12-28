package com.curso.springboot.blog_app.controller;

import com.curso.springboot.blog_app.dto.RoleDto;
import com.curso.springboot.blog_app.dto.UserDto;
import com.curso.springboot.blog_app.services.RoleService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@AllArgsConstructor
public class RoleController {
    private final RoleService roleService;

    @GetMapping("/role/{id}")
    public ResponseEntity<RoleDto> getUser(@PathVariable Integer id) {
        log.info("Buscando al role con id: {} ", id);
        RoleDto roleDto = roleService.getRoleById(id);
        return new ResponseEntity<>(roleDto, HttpStatus.OK);
    }

    @PostMapping("/role")
    public ResponseEntity<Void> saveUser(@Valid @RequestBody RoleDto roleDto) {
        roleService.saveRole(roleDto);
        return new ResponseEntity<>(null, HttpStatus.CREATED);
    }
}
