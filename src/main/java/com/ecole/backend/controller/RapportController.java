package com.ecole.backend.controller;

import com.ecole.backend.entity.Rapport;
import com.ecole.backend.service.RapportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rapports")
@RequiredArgsConstructor
public class RapportController {

    private final RapportService rapportService;

    @GetMapping("/eleve/{matricule}")
    public ResponseEntity<List<Rapport>> getByEleve(@PathVariable Long matricule) {
        return ResponseEntity.ok(rapportService.getRapportsByEleve(matricule));
    }

    @PostMapping
    public ResponseEntity<Rapport> create(@RequestBody Rapport rapport) {
        return ResponseEntity.ok(rapportService.createRapport(rapport));
    }
}
