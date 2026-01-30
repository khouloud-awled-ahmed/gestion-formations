package com.formation.controller;

import com.formation.dto.ReponseFormulaireDTO;
import com.formation.model.ReponseFormulaire;
import com.formation.service.ReponseFormulaireService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reponses")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ReponseFormulaireController {
    private final ReponseFormulaireService reponseService;
    
    @GetMapping
    public ResponseEntity<List<ReponseFormulaire>> getAllReponses() {
        return ResponseEntity.ok(reponseService.getAllReponses());
    }
    
    @GetMapping("/employe/{employeId}")
    public ResponseEntity<List<ReponseFormulaire>> getReponsesByEmployeId(@PathVariable Long employeId) {
        return ResponseEntity.ok(reponseService.getReponsesByEmployeId(employeId));
    }
    
    @GetMapping("/formulaire/{formulaireId}")
    public ResponseEntity<List<ReponseFormulaire>> getReponsesByFormulaireId(@PathVariable Long formulaireId) {
        return ResponseEntity.ok(reponseService.getReponsesByFormulaireId(formulaireId));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ReponseFormulaire> getReponseById(@PathVariable Long id) {
        return ResponseEntity.ok(reponseService.getReponseById(id));
    }
    
    @PostMapping
    public ResponseEntity<ReponseFormulaire> soumettreReponse(@RequestBody ReponseFormulaireDTO dto) {
        ReponseFormulaire reponse = reponseService.soumettreReponse(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(reponse);
    }
    
    @PutMapping("/{id}/approuver")
    public ResponseEntity<ReponseFormulaire> approuverReponse(
            @PathVariable Long id, 
            @RequestBody Map<String, String> body) {
        String commentaire = body.getOrDefault("commentaire", "");
        return ResponseEntity.ok(reponseService.approuverReponse(id, commentaire));
    }
    
    @PutMapping("/{id}/refuser")
    public ResponseEntity<ReponseFormulaire> refuserReponse(
            @PathVariable Long id, 
            @RequestBody Map<String, String> body) {
        String commentaire = body.getOrDefault("commentaire", "Refusé");
        return ResponseEntity.ok(reponseService.refuserReponse(id, commentaire));
    }
}