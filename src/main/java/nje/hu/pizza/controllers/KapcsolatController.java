package nje.hu.pizza.controllers;

import nje.hu.pizza.entities.Uzenet;
import nje.hu.pizza.repositories.UzenetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;

@Controller
public class KapcsolatController {

    @Autowired
    private UzenetRepository uzenetRepository;

    // Kapcsolat oldal megjelenítése
    @GetMapping("/kapcsolat")
    public String kapcsolatOldal(Model model) {
        return "contact";
    }

    // Üzenet küldése
    @PostMapping("/kapcsolat")
    public String uzenetKuldes(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String subject,
            @RequestParam String message,
            RedirectAttributes redirectAttributes,
            Model model) {

        // Validáció
        if (name == null || name.trim().isEmpty()) {
            model.addAttribute("error", "A név mező kötelező!");
            return "contact";
        }

        if (email == null || email.trim().isEmpty() || !email.contains("@")) {
            model.addAttribute("error", "Érvényes email cím megadása kötelező!");
            return "contact";
        }

        if (message == null || message.trim().isEmpty() || message.length() < 10) {
            model.addAttribute("error", "Az üzenet legalább 10 karakter hosszú legyen!");
            return "contact";
        }

        // Üzenet mentése
        Uzenet ujUzenet = new Uzenet();
        ujUzenet.setNev(name);
        ujUzenet.setEmail(email);
        ujUzenet.setTargy(subject);
        ujUzenet.setUzenet(message);
        ujUzenet.setSentAt(LocalDateTime.now());

        uzenetRepository.save(ujUzenet);

        redirectAttributes.addFlashAttribute("success", "Üzeneted sikeresen elküldtük! Hamarosan válaszolunk.");

        return "redirect:/kapcsolat";
    }
}