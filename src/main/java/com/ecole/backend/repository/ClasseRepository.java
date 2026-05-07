package com.ecole.backend.repository;

import com.ecole.backend.entity.Classe;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ClasseRepository extends JpaRepository<Classe, Long> {
    List<Classe> findByCycleIdCycle(Long idCycle);
}
