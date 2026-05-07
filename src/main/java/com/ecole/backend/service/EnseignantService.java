package com.ecole.backend.service;

import com.ecole.backend.entity.Enseignant;
import java.util.List;

public interface EnseignantService {
    List<Enseignant> getAllEnseignants();
    Enseignant getEnseignantById(Long id);
    Enseignant createEnseignant(Enseignant enseignant);
    Enseignant updateEnseignant(Long id, Enseignant enseignant);
}
