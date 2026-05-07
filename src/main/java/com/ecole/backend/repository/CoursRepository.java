package com.ecole.backend.repository;

import com.ecole.backend.entity.Cours;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CoursRepository extends JpaRepository<Cours, Long> {
    List<Cours> findByActifTrue();
    List<Cours> findByClasseIdClasse(Long idClasse);
}
