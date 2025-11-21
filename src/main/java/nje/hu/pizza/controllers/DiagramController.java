package nje.hu.pizza.controllers;

import nje.hu.pizza.entities.Kategoria;
import nje.hu.pizza.entities.Pizza;
import nje.hu.pizza.repositories.KategoriaRepository;
import nje.hu.pizza.repositories.PizzaRepository;
import nje.hu.pizza.repositories.RendelesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
public class DiagramController {

    @Autowired
    private PizzaRepository pizzaRepository;

    @Autowired
    private KategoriaRepository kategoriaRepository;

    @Autowired
    private RendelesRepository rendelesRepository;

    // Diagram oldal megjelenítése
    @GetMapping("/diagram")
    public String diagramOldal(Model model) {
        // Alapadatok átadása (opcionális)
        long osszesPizza = pizzaRepository.count();
        long osszesKategoria = kategoriaRepository.count();
        long osszesRendeles = rendelesRepository.count();

        model.addAttribute("osszesPizza", osszesPizza);
        model.addAttribute("osszesKategoria", osszesKategoria);
        model.addAttribute("osszesRendeles", osszesRendeles);

        return "diagram";
    }

    // REST API - Pizzák kategóriánként (JSON)
    @GetMapping("/api/diagram/pizzak-kategoriaval")
    @ResponseBody
    public Map<String, Object> getPizzakKategoriaval() {
        List<Pizza> pizzak = pizzaRepository.findAll();

        // Csoportosítás kategória szerint
        Map<String, Long> kategoriaSzamlalo = pizzak.stream()
                .collect(Collectors.groupingBy(
                        Pizza::getKategorianev,
                        Collectors.counting()
                ));

        Map<String, Object> result = new HashMap<>();
        result.put("labels", kategoriaSzamlalo.keySet());
        result.put("data", kategoriaSzamlalo.values());

        return result;
    }

    // REST API - Vegetáriánus vs Húsos arány
    @GetMapping("/api/diagram/vegetarianus-arany")
    @ResponseBody
    public Map<String, Object> getVegetarianusArany() {
        List<Pizza> osszesPizza = pizzaRepository.findAll();

        long vegetarianus = osszesPizza.stream()
                .filter(p -> p.getVegetarianus() != null && p.getVegetarianus())
                .count();

        long husos = osszesPizza.size() - vegetarianus;

        Map<String, Object> result = new HashMap<>();
        result.put("labels", List.of("Vegetáriánus", "Húsos"));
        result.put("data", List.of(vegetarianus, husos));

        return result;
    }

    // REST API - Kategóriák árak szerint
    @GetMapping("/api/diagram/kategoriak-arak")
    @ResponseBody
    public Map<String, Object> getKategoriakArak() {
        List<Kategoria> kategoriak = kategoriaRepository.findAll();

        // Rendezés ár szerint csökkenő sorrendben
        List<Kategoria> rendezettKategoriak = kategoriak.stream()
                .sorted((k1, k2) -> k2.getAr().compareTo(k1.getAr()))
                .collect(Collectors.toList());

        Map<String, Object> result = new HashMap<>();
        result.put("labels", rendezettKategoriak.stream()
                .map(Kategoria::getNev)
                .collect(Collectors.toList()));
        result.put("data", rendezettKategoriak.stream()
                .map(Kategoria::getAr)
                .collect(Collectors.toList()));

        return result;
    }

    // REST API - Legnépszerűbb pizzák (legtöbbet rendelt)
    @GetMapping("/api/diagram/nepszeru-pizzak")
    @ResponseBody
    public Map<String, Object> getNepszeruPizzak() {
        List<Object[]> nepszeruPizzak = rendelesRepository.findNepszeruPizzak();

        // Az első 5 legnépszerűbb
        List<Object[]> top5 = nepszeruPizzak.stream()
                .limit(5)
                .collect(Collectors.toList());

        Map<String, Object> result = new HashMap<>();
        result.put("labels", top5.stream()
                .map(row -> (String) row[0])
                .collect(Collectors.toList()));
        result.put("data", top5.stream()
                .map(row -> row[1])
                .collect(Collectors.toList()));

        return result;
    }
}