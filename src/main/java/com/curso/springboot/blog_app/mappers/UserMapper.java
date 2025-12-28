package com.curso.springboot.blog_app.mappers;

import com.curso.springboot.blog_app.dto.UserDto;
import com.curso.springboot.blog_app.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public User toEntity(UserDto dto) {
        if(dto == null){
            return null;
        }
        return User.builder()
                .username(dto.getUsername())
                .email(dto.getEmail())
                .password(dto.getPassword())
                .build();
    }

    public UserDto toDto(User user){
        if(user == null){
            return null;
        }
        return  UserDto.builder()
                .username(user.getUsername())
                .email(user.getEmail())
                .build();
    }
}
