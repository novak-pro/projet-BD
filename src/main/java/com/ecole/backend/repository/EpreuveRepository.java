package com.ecole.backend.repository;

import com.ecole.backend.entity.Epreuve;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EpreuveRepository extends JpaRepository<Epreuve, Long> {
}
