package com.ecole.backend.controller;

import com.ecole.backend.dto.request.PaiementRequest;
import com.ecole.backend.dto.response.PaiementResponse;
import com.ecole.backend.service.PaiementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/paiements")
@RequiredArgsConstructor
public class PaiementController {

    private final PaiementService paiementService;

    @GetMapping
    public ResponseEntity<List<PaiementResponse>> getAll() {
        return ResponseEntity.ok(paiementService.getAllPaiements());
    }

    @GetMapping("/eleve/{matricule}")
    public ResponseEntity<List<PaiementResponse>> getByEleve(@PathVariable Long matricule) {
        return ResponseEntity.ok(paiementService.getPaiementsByEleve(matricule));
    }

    @GetMapping("/total/{idAnnee}")
    public ResponseEntity<Float> getTotal(@PathVariable Long idAnnee) {
        return ResponseEntity.ok(paiementService.getTotalPaiements(idAnnee));
    }

    @PostMapping
    public ResponseEntity<PaiementResponse> create(@Valid @RequestBody PaiementRequest request) {
        return ResponseEntity.ok(paiementService.createPaiement(request));
    }
}
