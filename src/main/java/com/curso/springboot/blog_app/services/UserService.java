package com.curso.springboot.blog_app.services;

import com.curso.springboot.blog_app.dto.UserDto;
import com.curso.springboot.blog_app.exceptions.UserNotFoundException;
import com.curso.springboot.blog_app.mappers.UserMapper;
import com.curso.springboot.blog_app.model.User;
import com.curso.springboot.blog_app.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public UserDto getUser(Long id) {
        log.info("El usuario buscado es {}", id);
        return userRepository.findById(id).map(userMapper::toDto).orElseThrow(() -> new UserNotFoundException("User not found "+id));
    }

    @Transactional
    public void saveUser(UserDto userDto) {
        User userToSave = userMapper.toEntity(userDto);
        String  userPassword = userDto.getPassword();
        String encodePassword = passwordEncoder.encode(userPassword);
        userToSave.setPassword(encodePassword);
        userRepository.save(userToSave);
    }

}
