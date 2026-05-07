package com.ecole.backend.service.impl;

import com.ecole.backend.entity.Enseignant;
import com.ecole.backend.exception.ResourceNotFoundException;
import com.ecole.backend.repository.EnseignantRepository;
import com.ecole.backend.service.EnseignantService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EnseignantServiceImpl implements EnseignantService {

    private final EnseignantRepository enseignantRepository;

    @Override
    public List<Enseignant> getAllEnseignants() {
        return enseignantRepository.findByActifTrue();
    }

    @Override
    public Enseignant getEnseignantById(Long id) {
        return enseignantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enseignant non trouvé : " + id));
    }

    @Override
    public Enseignant createEnseignant(Enseignant enseignant) {
        return enseignantRepository.save(enseignant);
    }

    @Override
    public Enseignant updateEnseignant(Long id, Enseignant enseignant) {
        enseignant.setIdEnseignant(id);
        return enseignantRepository.save(enseignant);
    }
}
