package ru.kata.spring.boot_security.demo.controller;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.kata.spring.boot_security.demo.dto.CreateUserDTO;
import ru.kata.spring.boot_security.demo.dto.EditUserDTO;
import ru.kata.spring.boot_security.demo.model.User;
import ru.kata.spring.boot_security.demo.service.UserService;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;

    public AdminController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public String listUsers(Model model) {
        model.addAttribute("users", userService.findAll());
        model.addAttribute("allRoles", userService.findAllRoles());
        model.addAttribute("editUserDTO", new EditUserDTO());
        return "admin/users";
    }

    @GetMapping("/add")
    public String addUserForm(Model model) {
        model.addAttribute("createUserDTO", new CreateUserDTO());
        model.addAttribute("allRoles", userService.findAllRoles());
        return "admin/addUser";
    }

    @PostMapping("/add")
    public String addUser(
            @Valid @ModelAttribute("createUserDTO") CreateUserDTO createUserDTO,
            BindingResult bindingResult,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("createUserDTO", createUserDTO);
            model.addAttribute("allRoles", userService.findAllRoles());
            return "admin/addUser";
        }

        userService.createFromDto(createUserDTO);

        return "redirect:/admin";
    }

    @GetMapping("/delete")
    public String confirmDelete(@RequestParam Long id, Model model) {
        User user = userService.findById(id);
        model.addAttribute("user", user);
        return "admin/deleteUser";
    }

    @PostMapping("/delete")
    public String deleteUser(@RequestParam Long id) {
        userService.delete(id);
        return "redirect:/admin";
    }


    @GetMapping("/edit")
    public String editUserForm(@RequestParam("id") long id, Model model) {
        User user = userService.findById(id);
        if (user == null) {
            throw new EntityNotFoundException("User with id " + id + " not found");
        }

        EditUserDTO editUserDTO = new EditUserDTO();
        editUserDTO.setId(user.getId());
        editUserDTO.setName(user.getName());
        editUserDTO.setEmail(user.getEmail());
        editUserDTO.setAge(user.getAge());
        editUserDTO.setRoles(user.getRoles());

        model.addAttribute("editUserDTO", editUserDTO);
        model.addAttribute("allRoles", userService.findAllRoles());
        return "admin/editUser";
    }

    @PostMapping("/edit")
    public String editUser(
            @Valid @ModelAttribute("editUserDTO") EditUserDTO editUserDTO,
            BindingResult bindingResult,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("editUserDTO", editUserDTO);
            return "admin/editUser";
        }

        userService.updateFromDto(editUserDTO);

        return "redirect:/admin";
    }

//    @PostMapping("/delete")
//    public String deleteUser(@RequestParam("id") long id) {
//        User existingUser = userService.findById(id);
//        if (existingUser == null) {
//            throw new EntityNotFoundException("User with id " + id + " not found");
//        }
//
//        userService.delete(id);
//        return "redirect:/admin";
//    }

    @GetMapping("/profile")
    public String viewUserProfile(@RequestParam("id") Long id, Model model) {

        User user = userService.findById(id);
        if (user == null) {
            throw new EntityNotFoundException("User not found");
        }

        model.addAttribute("user", user);
        return "user/profile";
    }
}
