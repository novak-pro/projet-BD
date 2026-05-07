package com.ecole.backend.service;

import com.ecole.backend.entity.Classe;
import java.util.List;

public interface ClasseService {
    List<Classe> getAllClasses();
    Classe getClasseById(Long id);
    Classe createClasse(Classe classe);
    Classe updateClasse(Long id, Classe classe);
    void deleteClasse(Long id);
}
