package com.formation.controller;

import com.formation.dto.FormulaireDTO;
import com.formation.model.Formulaire;
import com.formation.service.FormulaireService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/formulaires")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class FormulaireController {
    private final FormulaireService formulaireService;
    
    @GetMapping
    public ResponseEntity<List<Formulaire>> getAllFormulaires() {
        return ResponseEntity.ok(formulaireService.getAllFormulaires());
    }
    
    @GetMapping("/publies")
    public ResponseEntity<List<Formulaire>> getFormulairesPublies() {
        return ResponseEntity.ok(formulaireService.getFormulairesPublies());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Formulaire> getFormulaireById(@PathVariable Long id) {
        return ResponseEntity.ok(formulaireService.getFormulaireById(id));
    }
    
    @PostMapping
    public ResponseEntity<Formulaire> createFormulaire(@RequestBody FormulaireDTO dto) {
        Formulaire formulaire = formulaireService.createFormulaire(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(formulaire);
    }
    
    @PutMapping("/{id}/publier")
    public ResponseEntity<Formulaire> publierFormulaire(@PathVariable Long id) {
        return ResponseEntity.ok(formulaireService.publierFormulaire(id));
    }
    
    @PostMapping("/{id}/formations")
    public ResponseEntity<Formulaire> ajouterFormations(
            @PathVariable Long id, 
            @RequestBody List<Long> formationIds) {
        return ResponseEntity.ok(formulaireService.ajouterFormations(id, formationIds));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFormulaire(@PathVariable Long id) {
        formulaireService.deleteFormulaire(id);
        return ResponseEntity.noContent().build();
    }
}