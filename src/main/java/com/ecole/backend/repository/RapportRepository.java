package com.ecole.backend.repository;

import com.ecole.backend.entity.Rapport;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RapportRepository extends JpaRepository<Rapport, Long> {
    List<Rapport> findByEleveMatricule(Long matricule);
}
