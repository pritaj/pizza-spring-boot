package nje.hu.pizza.controllers;

import nje.hu.pizza.entities.Kategoria;
import nje.hu.pizza.entities.Pizza;
import nje.hu.pizza.entities.Rendeles;
import nje.hu.pizza.repositories.KategoriaRepository;
import nje.hu.pizza.repositories.PizzaRepository;
import nje.hu.pizza.repositories.RendelesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.HashMap;
import java.util.Map;

import java.util.List;

@Controller
public class PizzaController {

    @Autowired
    private PizzaRepository pizzaRepository;

    @Autowired
    private KategoriaRepository kategoriaRepository;

    @Autowired
    private RendelesRepository rendelesRepository;

    // Pizzák oldal - Adatbázis menü
    @GetMapping("/pizzak")
    public String pizzakOldal(
            @RequestParam(required = false) String kategoria,
            @RequestParam(required = false) Boolean vegetarianus,
            Model model) {

        List<Pizza> pizzak;
        List<Kategoria> kategoriak = kategoriaRepository.findAll();

        // Szűrés kategória vagy vegetáriánus alapján
        if (kategoria != null && !kategoria.isEmpty()) {
            pizzak = pizzaRepository.findByKategorianev(kategoria);
            model.addAttribute("selectedKategoria", kategoria);
        } else if (vegetarianus != null) {
            pizzak = pizzaRepository.findByVegetarianus(vegetarianus);
            model.addAttribute("selectedVegetarianus", vegetarianus);
        } else {
            pizzak = pizzaRepository.findAll();
        }

        // Kategória Map létrehozása az árak egyszerű lekéréséhez
        Map<String, Integer> kategoriaArMap = new HashMap<>();
        for (Kategoria kat : kategoriak) {
            kategoriaArMap.put(kat.getNev(), kat.getAr());
        }

        model.addAttribute("pizzak", pizzak);
        model.addAttribute("kategoriak", kategoriak);
        model.addAttribute("kategoriaArMap", kategoriaArMap);
        model.addAttribute("pizzakSzama", pizzak.size());

        return "pizzak";
    }

    // Kategóriák részletes nézet
    @GetMapping("/kategoriak")
    public String kategoriakOldal(Model model) {
        List<Kategoria> kategoriak = kategoriaRepository.findAll();
        model.addAttribute("kategoriak", kategoriak);
        return "kategoriak";
    }

    // Rendelések megtekintése (csak bejelentkezett felhasználóknak)
    @GetMapping("/rendelesek")
    public String rendelesekOldal(Model model) {
        List<Rendeles> rendelesek = rendelesRepository.findAllByOrderByFelvetelDesc();
        model.addAttribute("rendelesek", rendelesek);
        return "rendelesek";
    }

    // Statisztikák
    @GetMapping("/statisztika")
    public String statisztikaOldal(Model model) {
        long osszesRendeles = rendelesRepository.count();
        long osszesPizza = pizzaRepository.count();
        long vegetarianusPizzak = pizzaRepository.findByVegetarianus(true).size();

        model.addAttribute("osszesRendeles", osszesRendeles);
        model.addAttribute("osszesPizza", osszesPizza);
        model.addAttribute("vegetarianusPizzak", vegetarianusPizzak);

        return "statisztika";
    }
}