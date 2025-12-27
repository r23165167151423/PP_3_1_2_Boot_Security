//package ru.kata.spring.boot_security.demo.util;
//
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.core.annotation.Order;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Component;
//import ru.kata.spring.boot_security.demo.dto.CreateUserDTO;
//import ru.kata.spring.boot_security.demo.model.Role;
//import ru.kata.spring.boot_security.demo.repository.RoleRepository;
//import ru.kata.spring.boot_security.demo.service.UserService;
//
//import java.util.Set;
//
//@Component
//@Order(2)
//public class AdminInitializer implements CommandLineRunner {
//
//    private final UserService userService;
//    private final RoleRepository roleRepository;
//    private final PasswordEncoder passwordEncoder;
//
//    public AdminInitializer(UserService userService,
//                            RoleRepository roleRepository,
//                            PasswordEncoder passwordEncoder) {
//        this.userService = userService;
//        this.roleRepository = roleRepository;
//        this.passwordEncoder = passwordEncoder;
//    }
//
//    @Override
//    public void run(String... args) {
//        Role adminRole = roleRepository.findByName("ROLE_ADMIN").orElseThrow();
//        Role userRole = roleRepository.findByName("ROLE_USER").orElseThrow();
//
//        if (userService.findByEmail("admin@admin.com") == null) {
//            CreateUserDTO createUserDTO = new CreateUserDTO();
//            createUserDTO.setName("admin");
//            createUserDTO.setEmail("admin@admin.com");
//            createUserDTO.setAge(99);
//            createUserDTO.setPassword("admin");
//
//            Set<Role> roles = Set.of(adminRole, userRole);
//
//            createUserDTO.setRoles(roles);
//
//            userService.createFromDto(createUserDTO);
//        }
//    }
//}
//
//
