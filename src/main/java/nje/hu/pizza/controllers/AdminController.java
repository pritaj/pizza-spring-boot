package nje.hu.pizza.controllers;

import nje.hu.pizza.entities.Role;
import nje.hu.pizza.entities.User;
import nje.hu.pizza.repositories.UserRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UserRepository userRepository;

    public AdminController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public String adminPage(Model model) {
        List<User> users = userRepository.findAll();

        long adminCount = users.stream()
                .filter(u -> u.getRole() == Role.ADMIN)
                .count();

        long userCount = users.stream()
                .filter(u -> u.getRole() == Role.USER)
                .count();

        model.addAttribute("users", users);
        model.addAttribute("adminCount", adminCount);
        model.addAttribute("userCount", userCount);

        return "admin";
    }

    @GetMapping("/users")
    public String listUsers(Model model) {
        List<User> users = userRepository.findAll();
        model.addAttribute("users", users);
        return "admin-users";
    }
}