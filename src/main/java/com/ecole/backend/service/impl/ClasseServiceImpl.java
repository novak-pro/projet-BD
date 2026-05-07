package com.ecole.backend.service.impl;

import com.ecole.backend.entity.Classe;
import com.ecole.backend.exception.ResourceNotFoundException;
import com.ecole.backend.repository.ClasseRepository;
import com.ecole.backend.service.ClasseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClasseServiceImpl implements ClasseService {

    private final ClasseRepository classeRepository;

    @Override
    public List<Classe> getAllClasses() { return classeRepository.findAll(); }

    @Override
    public Classe getClasseById(Long id) {
        return classeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Classe non trouvée : " + id));
    }

    @Override
    public Classe createClasse(Classe classe) { return classeRepository.save(classe); }

    @Override
    public Classe updateClasse(Long id, Classe classe) {
        classe.setIdClasse(id);
        return classeRepository.save(classe);
    }

    @Override
    public void deleteClasse(Long id) { classeRepository.deleteById(id); }
}
