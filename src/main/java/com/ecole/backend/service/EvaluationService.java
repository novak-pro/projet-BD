package com.ecole.backend.service;

import com.ecole.backend.dto.request.EvaluationRequest;
import com.ecole.backend.dto.response.EvaluationResponse;
import java.util.List;

public interface EvaluationService {
    List<EvaluationResponse> getEvaluationsByEleve(Long matricule);
    List<EvaluationResponse> getEvaluationsByCours(Long idCours);
    EvaluationResponse createEvaluation(EvaluationRequest request);
    EvaluationResponse updateEvaluation(Long id, EvaluationRequest request);
}
