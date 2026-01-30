package com.formation.controller;

import com.formation.dto.FormationDTO;
import com.formation.model.Formation;
import com.formation.service.FormationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/formations")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class FormationController {
    private final FormationService formationService;
    
    @GetMapping
    public ResponseEntity<List<Formation>> getAllFormations() {
        return ResponseEntity.ok(formationService.getAllFormations());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Formation> getFormationById(@PathVariable Long id) {
        return ResponseEntity.ok(formationService.getFormationById(id));
    }
    
    @PostMapping
    public ResponseEntity<Formation> createFormation(@RequestBody FormationDTO dto) {
        Formation formation = formationService.createFormation(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(formation);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Formation> updateFormation(
            @PathVariable Long id, 
            @RequestBody FormationDTO dto) {
        return ResponseEntity.ok(formationService.updateFormation(id, dto));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFormation(@PathVariable Long id) {
        formationService.deleteFormation(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/categorie/{categorie}")
    public ResponseEntity<List<Formation>> getFormationsByCategorie(@PathVariable String categorie) {
        return ResponseEntity.ok(formationService.getFormationsByCategorie(categorie));
    }
}