package nje.hu.pizza.controllers;

import nje.hu.pizza.entities.Role;
import nje.hu.pizza.entities.User;
import nje.hu.pizza.repositories.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;



@Controller
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Login oldal
    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    // Regisztráció oldal
    @GetMapping("/register")
    public String showRegistrationForm() {
        return "register";
    }

    // Regisztráció kezelése
    @PostMapping("/register")
    public String registerUser(@RequestParam String username,
                               @RequestParam String email,
                               @RequestParam String password,
                               @RequestParam String confirmPassword,
                               Model model) {

        if (userRepository.existsByUsername(username)) {
            model.addAttribute("error", "A felhasználónév már foglalt!");
            return "register";
        }

        if (userRepository.existsByEmail(email)) {
            model.addAttribute("error", "Az email cím már használatban van!");
            return "register";
        }

        if (!password.equals(confirmPassword)) {
            model.addAttribute("error", "A jelszavak nem egyeznek!");
            return "register";
        }

        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(Role.USER);

        userRepository.save(user);

        return "redirect:/login?registered";
    }
}