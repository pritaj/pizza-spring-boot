package nje.hu.pizza.controllers;

import nje.hu.pizza.entities.Pizza;
import nje.hu.pizza.repositories.PizzaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/pizzas")
public class PizzaRestController {

    @Autowired
    private PizzaRepository pizzaRepository;

    // GET /api/pizzas - Összes pizza listázása
    @GetMapping
    public ResponseEntity<List<Pizza>> getAllPizzas() {
        List<Pizza> pizzak = pizzaRepository.findAll();
        return ResponseEntity.ok(pizzak);
    }

    // GET /api/pizzas/{nev} - Egy adott pizza lekérése
    @GetMapping("/{nev}")
    public ResponseEntity<Pizza> getPizzaByNev(@PathVariable String nev) {
        Optional<Pizza> pizza = pizzaRepository.findById(nev);

        if (pizza.isPresent()) {
            return ResponseEntity.ok(pizza.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // POST /api/pizzas - Új pizza létrehozása
    @PostMapping
    public ResponseEntity<Pizza> createPizza(@RequestBody Pizza pizza) {
        // Ellenőrzés, hogy létezik-e már
        if (pizzaRepository.existsById(pizza.getNev())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        Pizza ujPizza = pizzaRepository.save(pizza);
        return ResponseEntity.status(HttpStatus.CREATED).body(ujPizza);
    }

    // PUT /api/pizzas/{nev} - Pizza módosítása
    @PutMapping("/{nev}")
    public ResponseEntity<Pizza> updatePizza(
            @PathVariable String nev,
            @RequestBody Pizza updatedPizza) {

        Optional<Pizza> pizzaOpt = pizzaRepository.findById(nev);

        if (pizzaOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Pizza pizza = pizzaOpt.get();
        pizza.setKategorianev(updatedPizza.getKategorianev());
        pizza.setVegetarianus(updatedPizza.getVegetarianus());

        Pizza savedPizza = pizzaRepository.save(pizza);
        return ResponseEntity.ok(savedPizza);
    }

    // DELETE /api/pizzas/{nev} - Pizza törlése
    @DeleteMapping("/{nev}")
    public ResponseEntity<Void> deletePizza(@PathVariable String nev) {
        Optional<Pizza> pizza = pizzaRepository.findById(nev);

        if (pizza.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        pizzaRepository.delete(pizza.get());
        return ResponseEntity.noContent().build();
    }
}