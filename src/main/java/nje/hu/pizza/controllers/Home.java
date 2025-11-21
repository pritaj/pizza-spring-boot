package nje.hu.pizza.controllers;

import nje.hu.pizza.repositories.KategoriaRepository;
import nje.hu.pizza.repositories.PizzaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Home {

    @Autowired
    private PizzaRepository pizzaRepository;

    @Autowired
    private KategoriaRepository kategoriaRepository;

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("pizzeriaNev", "Net Pizzéria");
        model.addAttribute("szlogen", "Éjjel-nappal nyitva - SMS-ben rendelhetsz!");
        model.addAttribute("leiras", "Óriási választék, gyors kiszállítás, minőségi alapanyagok!");
        model.addAttribute("pizzeriaNev", "Net Pizzéria");
        model.addAttribute("szlogen", "Éjjel-nappal nyitva - SMS-ben rendelhetsz!");
        model.addAttribute("leiras", "Óriási választék, gyors kiszállítás, minőségi alapanyagok!");


        // Adatbázis teszt - pizzák száma
        long pizzakSzama = pizzaRepository.count();
        model.addAttribute("pizzakSzama", pizzakSzama);

            return "index";
    }
}

