package ru.kata.spring.boot_security.demo.service;

import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import ru.kata.spring.boot_security.demo.dto.CreateUserDTO;
import ru.kata.spring.boot_security.demo.dto.EditUserDTO;
import ru.kata.spring.boot_security.demo.model.Role;
import ru.kata.spring.boot_security.demo.model.User;

import java.util.List;

@Service
public interface UserService {

    public List<User> findAll();

    public void delete(Long id);

    public User findById(Long id);

    public User findByEmail(String email);

    void createFromDto(@Valid CreateUserDTO createUserDTO);

    void updateFromDto(@Valid EditUserDTO editUserDTO);

    List<Role> findAllRoles();
}

