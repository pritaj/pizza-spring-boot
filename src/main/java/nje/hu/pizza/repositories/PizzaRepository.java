package nje.hu.pizza.repositories;


import nje.hu.pizza.entities.Pizza;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PizzaRepository extends JpaRepository<Pizza, String> {

    // Egyedi lekérdezések
    List<Pizza> findByVegetarianus(Boolean vegetarianus);
    List<Pizza> findByKategorianev(String kategorianev);
    //List<Pizza> findByNevContainingIgnoreCase(String nev);
}
