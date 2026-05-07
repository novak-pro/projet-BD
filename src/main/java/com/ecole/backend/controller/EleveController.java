package com.ecole.backend.controller;

import com.ecole.backend.dto.request.EleveRequest;
import com.ecole.backend.dto.response.EleveResponse;
import com.ecole.backend.service.EleveService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/eleves")
@RequiredArgsConstructor
public class EleveController {

    private final EleveService eleveService;

    @GetMapping
    public ResponseEntity<List<EleveResponse>> getAll() {
        return ResponseEntity.ok(eleveService.getAllEleves());
    }

    @GetMapping("/{matricule}")
    public ResponseEntity<EleveResponse> getOne(@PathVariable Long matricule) {
        return ResponseEntity.ok(eleveService.getEleveByMatricule(matricule));
    }

    @PostMapping
    public ResponseEntity<EleveResponse> create(@Valid @RequestBody EleveRequest request) {
        return ResponseEntity.ok(eleveService.createEleve(request));
    }

    @PutMapping("/{matricule}")
    public ResponseEntity<EleveResponse> update(@PathVariable Long matricule,
                                                 @Valid @RequestBody EleveRequest request) {
        return ResponseEntity.ok(eleveService.updateEleve(matricule, request));
    }

    @DeleteMapping("/{matricule}")
    public ResponseEntity<Void> delete(@PathVariable Long matricule) {
        eleveService.deleteEleve(matricule);
        return ResponseEntity.noContent().build();
    }
}
