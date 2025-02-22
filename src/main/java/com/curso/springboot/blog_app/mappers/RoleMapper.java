package com.curso.springboot.blog_app.mappers;

import com.curso.springboot.blog_app.dto.RoleDto;
import com.curso.springboot.blog_app.dto.UserDto;
import com.curso.springboot.blog_app.model.Role;
import com.curso.springboot.blog_app.model.User;
import org.springframework.stereotype.Component;

@Component
public class RoleMapper {
    public RoleDto toDto(Role role) {
        return role == null ? null : new RoleDto(role.getName(), role.getDescription());
    }

    public Role toEntity(RoleDto dto) {
        if(dto == null){
            return null;
        }
        return Role.builder()
                .name(dto.name())
                .description(dto.description())
                .build();
    }
}
