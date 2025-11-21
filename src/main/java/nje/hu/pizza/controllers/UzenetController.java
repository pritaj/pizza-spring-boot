package nje.hu.pizza.controllers;

import nje.hu.pizza.entities.Uzenet;
import nje.hu.pizza.repositories.UzenetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class UzenetController {

    @Autowired
    private UzenetRepository uzenetRepository;

    @GetMapping("/uzenet")
    public String uzenetekOldal(Model model) {
        List<Uzenet> uzenetek = uzenetRepository.findAllByOrderBySentAtDesc();
        model.addAttribute("uzenetek", uzenetek);
        return "uzenet";
    }
}