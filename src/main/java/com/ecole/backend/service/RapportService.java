package com.ecole.backend.service;

import com.ecole.backend.entity.Rapport;
import java.util.List;

public interface RapportService {
    List<Rapport> getRapportsByEleve(Long matricule);
    Rapport createRapport(Rapport rapport);
}
