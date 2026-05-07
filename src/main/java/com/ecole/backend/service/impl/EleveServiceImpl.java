package com.ecole.backend.service.impl;

import com.ecole.backend.dto.request.EleveRequest;
import com.ecole.backend.dto.response.EleveResponse;
import com.ecole.backend.entity.Eleve;
import com.ecole.backend.entity.VilleNaissance;
import com.ecole.backend.exception.ResourceNotFoundException;
import com.ecole.backend.repository.EleveRepository;
import com.ecole.backend.repository.VilleNaissanceRepository;
import com.ecole.backend.service.EleveService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EleveServiceImpl implements EleveService {

    private final EleveRepository eleveRepository;
    private final VilleNaissanceRepository villeNaissanceRepository;

    @Override
    public List<EleveResponse> getAllEleves() {
        return eleveRepository.findByActifTrue()
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public EleveResponse getEleveByMatricule(Long matricule) {
        Eleve eleve = eleveRepository.findById(matricule)
                .orElseThrow(() -> new ResourceNotFoundException("Élève non trouvé : " + matricule));
        return toResponse(eleve);
    }

    @Override
    public EleveResponse createEleve(EleveRequest request) {
        Eleve eleve = new Eleve();
        eleve.setNom(request.getNom());
        eleve.setPrenom(request.getPrenom());
        eleve.setDateNaissance(request.getDateNaissance());
        eleve.setLieuNaissance(request.getLieuNaissance());
        eleve.setSexe(request.getSexe());
        eleve.setLangue(request.getLangue());
        eleve.setActif(true);
        eleve.setIdAdmin(request.getIdAdmin());

        if (request.getIdVilleNaissance() != null) {
            VilleNaissance ville = villeNaissanceRepository.findById(request.getIdVilleNaissance())
                    .orElseThrow(() -> new ResourceNotFoundException("Ville non trouvée"));
            eleve.setVilleNaissance(ville);
        }

        return toResponse(eleveRepository.save(eleve));
    }

    @Override
    public EleveResponse updateEleve(Long matricule, EleveRequest request) {
        Eleve eleve = eleveRepository.findById(matricule)
                .orElseThrow(() -> new ResourceNotFoundException("Élève non trouvé : " + matricule));
        eleve.setNom(request.getNom());
        eleve.setPrenom(request.getPrenom());
        eleve.setDateNaissance(request.getDateNaissance());
        eleve.setLieuNaissance(request.getLieuNaissance());
        eleve.setSexe(request.getSexe());
        eleve.setLangue(request.getLangue());
        return toResponse(eleveRepository.save(eleve));
    }

    @Override
    public void deleteEleve(Long matricule) {
        Eleve eleve = eleveRepository.findById(matricule)
                .orElseThrow(() -> new ResourceNotFoundException("Élève non trouvé : " + matricule));
        eleve.setActif(false);
        eleveRepository.save(eleve);
    }

    private EleveResponse toResponse(Eleve eleve) {
        EleveResponse r = new EleveResponse();
        r.setMatricule(eleve.getMatricule());
        r.setNom(eleve.getNom());
        r.setPrenom(eleve.getPrenom());
        r.setDateNaissance(eleve.getDateNaissance());
        r.setLieuNaissance(eleve.getLieuNaissance());
        r.setSexe(eleve.getSexe());
        r.setLangue(eleve.getLangue());
        r.setPhotoURL(eleve.getPhotoURL());
        r.setActif(eleve.getActif());
        if (eleve.getVilleNaissance() != null)
            r.setVilleNaissance(eleve.getVilleNaissance().getLibelle());
        return r;
    }
}
