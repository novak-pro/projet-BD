package com.ecole.backend.repository;

import com.ecole.backend.entity.Enseignant;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EnseignantRepository extends JpaRepository<Enseignant, Long> {
    List<Enseignant> findByActifTrue();
}
