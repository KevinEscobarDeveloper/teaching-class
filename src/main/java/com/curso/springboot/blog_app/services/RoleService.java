package com.curso.springboot.blog_app.services;

import com.curso.springboot.blog_app.dto.RoleDto;
import com.curso.springboot.blog_app.dto.UserDto;
import com.curso.springboot.blog_app.exceptions.RoleNotFound;
import com.curso.springboot.blog_app.mappers.RoleMapper;
import com.curso.springboot.blog_app.model.Role;
import com.curso.springboot.blog_app.model.User;
import com.curso.springboot.blog_app.repository.RoleRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class RoleService {
    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;

    public RoleDto getRoleById(Integer id) {
        log.info("Obteniendo el role {}", id);
        Role role = roleRepository.findById(id).orElseThrow(() -> new RoleNotFound("Entidad no encontrada para el id: "+id));
        return roleMapper.toDto(role);
    }

    @Transactional
    public void saveRole(RoleDto roleDto) {
        Role roleToSave = roleMapper.toEntity(roleDto);
        roleRepository.save(roleToSave);
    }
}
