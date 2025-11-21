package nje.hu.pizza.repositories;

import nje.hu.pizza.entities.Kategoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface KategoriaRepository extends JpaRepository<Kategoria, String> {

    // Kategóriák rendezve ár szerint
    List<Kategoria> findAllByOrderByArAsc();

    // Drágább kategóriák mint X
    List<Kategoria> findByArGreaterThan(Integer ar);

    // Olcsóbb kategóriák mint X
    List<Kategoria> findByArLessThan(Integer ar);
}