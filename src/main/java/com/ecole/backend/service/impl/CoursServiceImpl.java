package com.ecole.backend.service.impl;

import com.ecole.backend.entity.Cours;
import com.ecole.backend.exception.ResourceNotFoundException;
import com.ecole.backend.repository.CoursRepository;
import com.ecole.backend.service.CoursService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CoursServiceImpl implements CoursService {

    private final CoursRepository coursRepository;

    @Override
    public List<Cours> getAllCours() { return coursRepository.findByActifTrue(); }

    @Override
    public List<Cours> getCoursByClasse(Long idClasse) {
        return coursRepository.findByClasseIdClasse(idClasse);
    }

    @Override
    public Cours getCoursById(Long id) {
        return coursRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cours non trouvé : " + id));
    }

    @Override
    public Cours createCours(Cours cours) { return coursRepository.save(cours); }

    @Override
    public Cours updateCours(Long id, Cours cours) {
        cours.setIdCours(id);
        return coursRepository.save(cours);
    }

    @Override
    public void deleteCours(Long id) {
        Cours cours = getCoursById(id);
        cours.setActif(false);
        coursRepository.save(cours);
    }
}
