package com.formation.controller;

import com.formation.dto.PropositionFormationDTO;
import com.formation.model.PropositionFormation;
import com.formation.model.StatutProposition;
import com.formation.service.PropositionFormationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/propositions")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class PropositionFormationController {
    private final PropositionFormationService propositionService;
    
    @GetMapping
    public ResponseEntity<List<PropositionFormation>> getAllPropositions() {
        return ResponseEntity.ok(propositionService.getAllPropositions());
    }
    
    @GetMapping("/employe/{employeId}")
    public ResponseEntity<List<PropositionFormation>> getPropositionsByEmployeId(@PathVariable Long employeId) {
        return ResponseEntity.ok(propositionService.getPropositionsByEmployeId(employeId));
    }
    
    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<PropositionFormation>> getPropositionsByStatut(@PathVariable String statut) {
        StatutProposition statutEnum = StatutProposition.valueOf(statut.toUpperCase());
        return ResponseEntity.ok(propositionService.getPropositionsByStatut(statutEnum));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<PropositionFormation> getPropositionById(@PathVariable Long id) {
        return ResponseEntity.ok(propositionService.getPropositionById(id));
    }
    
    @PostMapping
    public ResponseEntity<PropositionFormation> proposerFormation(@RequestBody PropositionFormationDTO dto) {
        PropositionFormation proposition = propositionService.proposerFormation(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(proposition);
    }
    
    @PutMapping("/{id}/approuver")
    public ResponseEntity<PropositionFormation> approuverProposition(
            @PathVariable Long id, 
            @RequestBody Map<String, String> body) {
        String commentaire = body.getOrDefault("commentaire", "Approuvée");
        return ResponseEntity.ok(propositionService.approuverProposition(id, commentaire));
    }
    
    @PutMapping("/{id}/refuser")
    public ResponseEntity<PropositionFormation> refuserProposition(
            @PathVariable Long id, 
            @RequestBody Map<String, String> body) {
        String commentaire = body.getOrDefault("commentaire", "Refusée");
        return ResponseEntity.ok(propositionService.refuserProposition(id, commentaire));
    }
}