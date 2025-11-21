package nje.hu.pizza.repositories;


import nje.hu.pizza.entities.Kapcsolat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface KapcsolatRepository extends JpaRepository<Kapcsolat, Integer> {

    // Legújabb üzenetek először
    List<Kapcsolat> findAllByOrderBySentAtDesc();

    // Email alapján keresés
    List<Kapcsolat> findByEmail(String email);
}