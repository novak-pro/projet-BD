package com.ecole.backend.repository;

import com.ecole.backend.entity.Personne;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PersonneRepository extends JpaRepository<Personne, Long> {
    Optional<Personne> findByUsername(String username);
}
