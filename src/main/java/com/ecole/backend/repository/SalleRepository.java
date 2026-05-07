package com.ecole.backend.repository;

import com.ecole.backend.entity.Salle;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SalleRepository extends JpaRepository<Salle, Long> {
    List<Salle> findByActifTrue();
}
