package com.formation.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.formation.dto.EmployeDTO;
import com.formation.model.Employe;
import com.formation.repository.EmployeRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/employes")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class EmployeController {
    private final EmployeRepository employeRepository;
    
    @GetMapping
    public ResponseEntity<List<Employe>> getAllEmployes() {
        return ResponseEntity.ok(employeRepository.findAll());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Employe> getEmployeById(@PathVariable Long id) {
        return ResponseEntity.ok(employeRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Employé non trouvé")));
    }
    
    @PostMapping
    public ResponseEntity<Employe> createEmploye(@RequestBody EmployeDTO dto) {
        Employe employe = new Employe();
        employe.setMatricule(dto.getMatricule());
        employe.setNom(dto.getNom());
        employe.setPrenom(dto.getPrenom());
        employe.setEmail(dto.getEmail());
        employe.setTelephone(dto.getTelephone());
        employe.setPoste(dto.getPoste());
        employe.setDepartement(dto.getDepartement());
        
        Employe saved = employeRepository.save(employe);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}