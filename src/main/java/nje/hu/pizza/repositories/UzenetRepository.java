package nje.hu.pizza.repositories;

import nje.hu.pizza.entities.Uzenet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UzenetRepository extends JpaRepository<Uzenet, Long> {

    // Üzenetek fordított időrendben (legfrissebb elől)
    List<Uzenet> findAllByOrderBySentAtDesc();
}