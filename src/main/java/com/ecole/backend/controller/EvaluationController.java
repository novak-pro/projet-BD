package com.ecole.backend.controller;

import com.ecole.backend.dto.request.EvaluationRequest;
import com.ecole.backend.dto.response.EvaluationResponse;
import com.ecole.backend.service.EvaluationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/evaluations")
@RequiredArgsConstructor
public class EvaluationController {

    private final EvaluationService evaluationService;

    @GetMapping("/eleve/{matricule}")
    public ResponseEntity<List<EvaluationResponse>> getByEleve(@PathVariable Long matricule) {
        return ResponseEntity.ok(evaluationService.getEvaluationsByEleve(matricule));
    }

    @GetMapping("/cours/{idCours}")
    public ResponseEntity<List<EvaluationResponse>> getByCours(@PathVariable Long idCours) {
        return ResponseEntity.ok(evaluationService.getEvaluationsByCours(idCours));
    }

    @PostMapping
    public ResponseEntity<EvaluationResponse> create(@RequestBody EvaluationRequest request) {
        return ResponseEntity.ok(evaluationService.createEvaluation(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EvaluationResponse> update(@PathVariable Long id,
                                                      @RequestBody EvaluationRequest request) {
        return ResponseEntity.ok(evaluationService.updateEvaluation(id, request));
    }
}
