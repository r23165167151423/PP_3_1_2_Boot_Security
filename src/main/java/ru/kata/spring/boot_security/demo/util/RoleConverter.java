package ru.kata.spring.boot_security.demo.util;

import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;
import ru.kata.spring.boot_security.demo.model.Role;
import ru.kata.spring.boot_security.demo.repository.RoleRepository;

@Component
public class RoleConverter implements Converter<String, Role> {
    private final RoleRepository repo;
    public RoleConverter(RoleRepository repo) { this.repo = repo; }
    @Override
    public Role convert(String id) {
        return repo.findById(Long.valueOf(id)).orElse(null);
    }
}

