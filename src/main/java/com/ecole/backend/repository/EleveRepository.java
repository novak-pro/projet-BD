package com.ecole.backend.repository;

import com.ecole.backend.entity.Eleve;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EleveRepository extends JpaRepository<Eleve, Long> {
    List<Eleve> findByActifTrue();
    List<Eleve> findByNomContainingIgnoreCase(String nom);
}
