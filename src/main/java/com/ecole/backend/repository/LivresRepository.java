package com.ecole.backend.repository;

import com.ecole.backend.entity.Livres;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LivresRepository extends JpaRepository<Livres, Long> {
    List<Livres> findByTitreContainingIgnoreCase(String titre);
}
