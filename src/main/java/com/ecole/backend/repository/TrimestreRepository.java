package com.ecole.backend.repository;

import com.ecole.backend.entity.Trimestre;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TrimestreRepository extends JpaRepository<Trimestre, Long> {
    List<Trimestre> findByAnneeAcademiqueIdAnnee(Long idAnnee);
}
