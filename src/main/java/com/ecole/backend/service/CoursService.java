package com.ecole.backend.service;

import com.ecole.backend.entity.Cours;
import java.util.List;

public interface CoursService {
    List<Cours> getAllCours();
    List<Cours> getCoursByClasse(Long idClasse);
    Cours getCoursById(Long id);
    Cours createCours(Cours cours);
    Cours updateCours(Long id, Cours cours);
    void deleteCours(Long id);
}
