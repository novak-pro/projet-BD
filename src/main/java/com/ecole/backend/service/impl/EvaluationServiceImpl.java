package com.ecole.backend.service.impl;

import com.ecole.backend.dto.request.EvaluationRequest;
import com.ecole.backend.dto.response.EvaluationResponse;
import com.ecole.backend.entity.*;
import com.ecole.backend.exception.ResourceNotFoundException;
import com.ecole.backend.repository.*;
import com.ecole.backend.service.EvaluationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EvaluationServiceImpl implements EvaluationService {

    private final EvaluationRepository evaluationRepository;
    private final EleveRepository eleveRepository;
    private final EpreuveRepository epreuveRepository;
    private final CoursRepository coursRepository;
    private final SessionRepository sessionRepository;

    @Override
    public List<EvaluationResponse> getEvaluationsByEleve(Long matricule) {
        return evaluationRepository.findByEleveMatricule(matricule)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public List<EvaluationResponse> getEvaluationsByCours(Long idCours) {
        return evaluationRepository.findByCoursIdCours(idCours)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public EvaluationResponse createEvaluation(EvaluationRequest request) {
        Evaluation e = new Evaluation();
        e.setNote(request.getNote());
        e.setAppreciation(request.getAppreciation());
        e.setIdPers(request.getIdPers());

        e.setEleve(eleveRepository.findById(request.getMatricule())
                .orElseThrow(() -> new ResourceNotFoundException("Élève non trouvé")));
        e.setEpreuve(epreuveRepository.findById(request.getIdEpreuve())
                .orElseThrow(() -> new ResourceNotFoundException("Épreuve non trouvée")));
        e.setCours(coursRepository.findById(request.getIdCours())
                .orElseThrow(() -> new ResourceNotFoundException("Cours non trouvé")));
        e.setSession(sessionRepository.findById(request.getIdSession())
                .orElseThrow(() -> new ResourceNotFoundException("Session non trouvée")));

        return toResponse(evaluationRepository.save(e));
    }

    @Override
    public EvaluationResponse updateEvaluation(Long id, EvaluationRequest request) {
        Evaluation e = evaluationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Évaluation non trouvée : " + id));
        e.setNote(request.getNote());
        e.setAppreciation(request.getAppreciation());
        return toResponse(evaluationRepository.save(e));
    }

    private EvaluationResponse toResponse(Evaluation e) {
        EvaluationResponse r = new EvaluationResponse();
        r.setIdEval(e.getIdEval());
        r.setNote(e.getNote());
        r.setAppreciation(e.getAppreciation());
        if (e.getEleve() != null) {
            r.setNomEleve(e.getEleve().getNom());
            r.setPrenomEleve(e.getEleve().getPrenom());
            r.setMatricule(e.getEleve().getMatricule());
        }
        if (e.getCours() != null) {
            r.setCours(e.getCours().getLibelle());
            r.setCoefficient(e.getCours().getCoefficient());
        }
        if (e.getSession() != null) r.setSession(e.getSession().getLibelle());
        return r;
    }
}
