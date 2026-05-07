package com.ecole.backend.controller;

import com.ecole.backend.dto.response.DashboardResponse;
import com.ecole.backend.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final EleveRepository eleveRepository;
    private final EnseignantRepository enseignantRepository;
    private final ClasseRepository classeRepository;
    private final PaiementRepository paiementRepository;

    @GetMapping
    public ResponseEntity<DashboardResponse> getDashboard() {
        DashboardResponse r = new DashboardResponse();
        r.setTotalEleves(eleveRepository.count());
        r.setTotalEnseignants(enseignantRepository.count());
        r.setTotalClasses(classeRepository.count());
        r.setElevesActifs((long) eleveRepository.findByActifTrue().size());
        r.setTotalPaiements(0f);
        return ResponseEntity.ok(r);
    }
}
