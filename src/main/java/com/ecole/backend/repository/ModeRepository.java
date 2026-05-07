package com.ecole.backend.repository;

import com.ecole.backend.entity.Mode;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ModeRepository extends JpaRepository<Mode, Long> {
}
