package com.ecole.backend.repository;

import com.ecole.backend.entity.Session;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SessionRepository extends JpaRepository<Session, Long> {
    List<Session> findByTrimestreIdTrimes(Long idTrimes);
}
