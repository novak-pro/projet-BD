package com.ecole.backend.repository;

import com.ecole.backend.entity.Parents;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ParentsRepository extends JpaRepository<Parents, Long> {
    List<Parents> findByEleveMatricule(Long matricule);
}
