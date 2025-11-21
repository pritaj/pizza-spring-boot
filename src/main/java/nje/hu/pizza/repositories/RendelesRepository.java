package nje.hu.pizza.repositories;

import nje.hu.pizza.entities.Rendeles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface RendelesRepository extends JpaRepository<Rendeles, Integer> {

    // Rendelések időrendben (legújabb először)
    List<Rendeles> findAllByOrderByFelvetelDesc();

    // Rendelések időszak szerint
    List<Rendeles> findByFelvetelBetween(LocalDateTime start, LocalDateTime end);

    // Adott pizza rendelései
    List<Rendeles> findByPizzanev(String pizzanev);

    // Legutóbbi N rendelés
    List<Rendeles> findTop10ByOrderByFelvetelDesc();

    // Összes darab számolása
    @Query("SELECT SUM(r.darab) FROM Rendeles r")
    Long sumOsszesRendeltDarab();

    // Legnépszerűbb pizzák (legtöbbet rendelt)
    @Query("SELECT r.pizzanev, SUM(r.darab) as darab FROM Rendeles r GROUP BY r.pizzanev ORDER BY darab DESC")
    List<Object[]> findNepszeruPizzak();
}