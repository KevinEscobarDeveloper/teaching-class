package com.curso.springboot.blog_app.repository;

import com.curso.springboot.blog_app.model.Role;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends CrudRepository<Role, Integer> {
}
