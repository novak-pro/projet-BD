package com.ecole.backend.controller;

import com.ecole.backend.entity.Cours;
import com.ecole.backend.service.CoursService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cours")
@RequiredArgsConstructor
public class CoursController {

    private final CoursService coursService;

    @GetMapping
    public ResponseEntity<List<Cours>> getAll() {
        return ResponseEntity.ok(coursService.getAllCours());
    }

    @GetMapping("/classe/{idClasse}")
    public ResponseEntity<List<Cours>> getByClasse(@PathVariable Long idClasse) {
        return ResponseEntity.ok(coursService.getCoursByClasse(idClasse));
    }

    @PostMapping
    public ResponseEntity<Cours> create(@RequestBody Cours cours) {
        return ResponseEntity.ok(coursService.createCours(cours));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cours> update(@PathVariable Long id, @RequestBody Cours cours) {
        return ResponseEntity.ok(coursService.updateCours(id, cours));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        coursService.deleteCours(id);
        return ResponseEntity.noContent().build();
    }
}
