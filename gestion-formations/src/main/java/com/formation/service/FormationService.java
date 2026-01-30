package com.formation.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.formation.dto.FormationDTO;
import com.formation.model.Formation;
import com.formation.repository.FormationRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FormationService {
    private final FormationRepository formationRepository;
    
    public List<Formation> getAllFormations() {
        return formationRepository.findAll();
    }
    
    public Formation getFormationById(Long id) {
        return formationRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Formation non trouvée avec l'ID: " + id));
    }
    
    @Transactional
    public Formation createFormation(FormationDTO dto) {
        Formation formation = new Formation();
        formation.setTitre(dto.getTitre());
        formation.setDescription(dto.getDescription());
        formation.setCategorie(dto.getCategorie());
        formation.setOutilsTechnologies(dto.getOutilsTechnologies());
        formation.setDuree(dto.getDuree());
        formation.setNiveau(dto.getNiveau());
        formation.setDateDebut(dto.getDateDebut());
        formation.setDateFin(dto.getDateFin());
        formation.setCapaciteMax(dto.getCapaciteMax());
        formation.setPrerequis(dto.getPrerequis());
        
        return formationRepository.save(formation);
    }
    
    @Transactional
    public Formation updateFormation(Long id, FormationDTO dto) {
        Formation formation = getFormationById(id);
        formation.setTitre(dto.getTitre());
        formation.setDescription(dto.getDescription());
        formation.setCategorie(dto.getCategorie());
        formation.setOutilsTechnologies(dto.getOutilsTechnologies());
        formation.setDuree(dto.getDuree());
        formation.setNiveau(dto.getNiveau());
        formation.setDateDebut(dto.getDateDebut());
        formation.setDateFin(dto.getDateFin());
        formation.setCapaciteMax(dto.getCapaciteMax());
        formation.setPrerequis(dto.getPrerequis());
        
        return formationRepository.save(formation);
    }
    
    @Transactional
    public void deleteFormation(Long id) {
        formationRepository.deleteById(id);
    }
    
    public List<Formation> getFormationsByCategorie(String categorie) {
        return formationRepository.findByCategorie(categorie);
    }
}