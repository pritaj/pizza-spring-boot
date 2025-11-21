package nje.hu.pizza.controllers;

import nje.hu.pizza.entities.Kategoria;
import nje.hu.pizza.entities.Pizza;
import nje.hu.pizza.repositories.KategoriaRepository;
import nje.hu.pizza.repositories.PizzaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/crud")
public class PizzaCrudController {

    @Autowired
    private PizzaRepository pizzaRepository;

    @Autowired
    private KategoriaRepository kategoriaRepository;

    // LISTA - Összes pizza megjelenítése
    @GetMapping
    public String pizzaLista(Model model) {
        List<Pizza> pizzak = pizzaRepository.findAll();
        List<Kategoria> kategoriak = kategoriaRepository.findAll();

        model.addAttribute("pizzak", pizzak);
        model.addAttribute("kategoriak", kategoriak);

        return "crud";
    }

    // ÚJ PIZZA HOZZÁADÁSA - Form megjelenítése
    @GetMapping("/new")
    public String ujPizzaForm(Model model) {
        List<Kategoria> kategoriak = kategoriaRepository.findAll();
        model.addAttribute("kategoriak", kategoriak);
        model.addAttribute("pizza", new Pizza());
        return "pizza-form";
    }

    // ÚJ PIZZA MENTÉSE
    @PostMapping("/save")
    public String pizzaMentes(
            @RequestParam String nev,
            @RequestParam String kategorianev,
            @RequestParam(required = false) Boolean vegetarianus,
            RedirectAttributes redirectAttributes) {

        // Ellenőrzés, hogy létezik-e már
        if (pizzaRepository.existsById(nev)) {
            redirectAttributes.addFlashAttribute("error", "Ez a pizza már létezik!");
            return "redirect:/crud/new";
        }

        Pizza pizza = new Pizza();
        pizza.setNev(nev);
        pizza.setKategorianev(kategorianev);
        pizza.setVegetarianus(vegetarianus != null && vegetarianus);

        pizzaRepository.save(pizza);

        redirectAttributes.addFlashAttribute("success", "Pizza sikeresen hozzáadva!");
        return "redirect:/crud";
    }

    // MÓDOSÍTÁS - Form megjelenítése
    @GetMapping("/edit/{nev}")
    public String szerkesztesForm(@PathVariable String nev, Model model) {
        Optional<Pizza> pizza = pizzaRepository.findById(nev);

        if (pizza.isEmpty()) {
            return "redirect:/crud";
        }

        List<Kategoria> kategoriak = kategoriaRepository.findAll();
        model.addAttribute("kategoriak", kategoriak);
        model.addAttribute("pizza", pizza.get());
        model.addAttribute("edit", true);

        return "pizza-form";
    }

    // MÓDOSÍTÁS MENTÉSE
    @PostMapping("/update/{originalNev}")
    public String pizzaFrissites(
            @PathVariable String originalNev,
            @RequestParam String nev,
            @RequestParam String kategorianev,
            @RequestParam(required = false) Boolean vegetarianus,
            RedirectAttributes redirectAttributes) {

        Optional<Pizza> pizzaOpt = pizzaRepository.findById(originalNev);

        if (pizzaOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Pizza nem található!");
            return "redirect:/crud";
        }

        Pizza pizza = pizzaOpt.get();

        // Ha a név változott, töröljük a régit és új néven mentjük
        if (!originalNev.equals(nev)) {
            pizzaRepository.delete(pizza);
            pizza.setNev(nev);
        }

        pizza.setKategorianev(kategorianev);
        pizza.setVegetarianus(vegetarianus != null && vegetarianus);

        pizzaRepository.save(pizza);

        redirectAttributes.addFlashAttribute("success", "Pizza sikeresen frissítve!");
        return "redirect:/crud";
    }

    // TÖRLÉS
    @PostMapping("/delete/{nev}")
    public String pizzaTorles(@PathVariable String nev, RedirectAttributes redirectAttributes) {
        Optional<Pizza> pizza = pizzaRepository.findById(nev);

        if (pizza.isPresent()) {
            pizzaRepository.delete(pizza.get());
            redirectAttributes.addFlashAttribute("success", "Pizza sikeresen törölve!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Pizza nem található!");
        }

        return "redirect:/crud";
    }
}