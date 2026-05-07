package com.ecole.backend.service.impl;

import com.ecole.backend.entity.Rapport;
import com.ecole.backend.repository.RapportRepository;
import com.ecole.backend.service.RapportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RapportServiceImpl implements RapportService {

    private final RapportRepository rapportRepository;

    @Override
    public List<Rapport> getRapportsByEleve(Long matricule) {
        return rapportRepository.findByEleveMatricule(matricule);
    }

    @Override
    public Rapport createRapport(Rapport rapport) {
        return rapportRepository.save(rapport);
    }
}
