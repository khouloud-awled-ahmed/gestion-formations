package com.formation.service;

import com.formation.dto.FormulaireDTO;
import com.formation.model.Formation;
import com.formation.model.Formulaire;
import com.formation.repository.FormationRepository;
import com.formation.repository.FormulaireRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FormulaireService {
    private final FormulaireRepository formulaireRepository;
    private final FormationRepository formationRepository;
    
    public List<Formulaire> getAllFormulaires() {
        return formulaireRepository.findAll();
    }
    
    public List<Formulaire> getFormulairesPublies() {
        return formulaireRepository.findByPublieTrue();
    }
    
    public Formulaire getFormulaireById(Long id) {
        return formulaireRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Formulaire non trouvé avec l'ID: " + id));
    }
    
    @Transactional
    public Formulaire createFormulaire(FormulaireDTO dto) {
        Formulaire formulaire = new Formulaire();
        formulaire.setTitre(dto.getTitre());
        formulaire.setDescription(dto.getDescription());
        formulaire.setDateCreation(LocalDateTime.now());
        formulaire.setDateExpiration(dto.getDateExpiration());
        formulaire.setStatut("BROUILLON");
        formulaire.setPublie(false);
        
        // Ajouter les formations au formulaire
        if (dto.getFormationIds() != null && !dto.getFormationIds().isEmpty()) {
            List<Formation> formations = dto.getFormationIds().stream()
                .map(formationRepository::findById)
                .filter(opt -> opt.isPresent())
                .map(opt -> opt.get())
                .collect(Collectors.toList());
            formulaire.setFormations(formations);
        }
        
        return formulaireRepository.save(formulaire);
    }
    
    @Transactional
    public Formulaire publierFormulaire(Long id) {
        Formulaire formulaire = getFormulaireById(id);
        formulaire.setPublie(true);
        formulaire.setStatut("PUBLIE");
        return formulaireRepository.save(formulaire);
    }
    
    @Transactional
    public Formulaire ajouterFormations(Long formulaireId, List<Long> formationIds) {
        Formulaire formulaire = getFormulaireById(formulaireId);
        
        List<Formation> formations = formationIds.stream()
            .map(formationRepository::findById)
            .filter(opt -> opt.isPresent())
            .map(opt -> opt.get())
            .collect(Collectors.toList());
        
        if (formulaire.getFormations() == null) {
            formulaire.setFormations(formations);
        } else {
            formulaire.getFormations().addAll(formations);
        }
        
        return formulaireRepository.save(formulaire);
    }
    
    @Transactional
    public void deleteFormulaire(Long id) {
        formulaireRepository.deleteById(id);
    }
}