package com.ecole.backend.repository;

import com.ecole.backend.entity.Evaluation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EvaluationRepository extends JpaRepository<Evaluation, Long> {
    List<Evaluation> findByEleveMatricule(Long matricule);
    List<Evaluation> findByCoursIdCours(Long idCours);
    List<Evaluation> findBySessionIdSession(Long idSession);
}
