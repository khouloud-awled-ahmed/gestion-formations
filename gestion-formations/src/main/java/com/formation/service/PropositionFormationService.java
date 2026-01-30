package com.formation.service;

import com.formation.dto.PropositionFormationDTO;
import com.formation.model.Employe;
import com.formation.model.Formation;
import com.formation.model.PropositionFormation;
import com.formation.model.StatutProposition;
import com.formation.repository.EmployeRepository;
import com.formation.repository.FormationRepository;
import com.formation.repository.PropositionFormationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PropositionFormationService {
    private final PropositionFormationRepository propositionRepository;
    private final EmployeRepository employeRepository;
    private final FormationRepository formationRepository;
    
    public List<PropositionFormation> getAllPropositions() {
        return propositionRepository.findAll();
    }
    
    public List<PropositionFormation> getPropositionsByEmployeId(Long employeId) {
        return propositionRepository.findByEmployeId(employeId);
    }
    
    public List<PropositionFormation> getPropositionsByStatut(StatutProposition statut) {
        return propositionRepository.findByStatut(statut);
    }
    
    public PropositionFormation getPropositionById(Long id) {
        return propositionRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Proposition non trouvée avec l'ID: " + id));
    }
    
    @Transactional
    public PropositionFormation proposerFormation(PropositionFormationDTO dto) {
        Employe employe = employeRepository.findById(dto.getEmployeId())
            .orElseThrow(() -> new RuntimeException("Employé non trouvé"));
        
        PropositionFormation proposition = new PropositionFormation();
        proposition.setEmploye(employe);
        proposition.setTitrePropose(dto.getTitrePropose());
        proposition.setDescription(dto.getDescription());
        proposition.setCategorie(dto.getCategorie());
        proposition.setOutilsPropose(dto.getOutilsPropose());
        proposition.setJustification(dto.getJustification());
        proposition.setObjectif(dto.getObjectif());
        proposition.setDateProposition(LocalDateTime.now());
        proposition.setStatut(StatutProposition.EN_ATTENTE);
        
        return propositionRepository.save(proposition);
    }
    
    @Transactional
    public PropositionFormation approuverProposition(Long id, String commentaireRH) {
        PropositionFormation proposition = getPropositionById(id);
        proposition.setStatut(StatutProposition.APPROUVEE);
        proposition.setCommentaireRH(commentaireRH);
        
        // Créer une nouvelle formation à partir de la proposition
        Formation nouvelleFormation = new Formation();
        nouvelleFormation.setTitre(proposition.getTitrePropose());
        nouvelleFormation.setDescription(proposition.getDescription());
        nouvelleFormation.setCategorie(proposition.getCategorie());
        nouvelleFormation.setOutilsTechnologies(proposition.getOutilsPropose());
        
        Formation savedFormation = formationRepository.save(nouvelleFormation);
        proposition.setFormation(savedFormation);
        
        return propositionRepository.save(proposition);
    }
    
    @Transactional
    public PropositionFormation refuserProposition(Long id, String commentaireRH) {
        PropositionFormation proposition = getPropositionById(id);
        proposition.setStatut(StatutProposition.REFUSEE);
        proposition.setCommentaireRH(commentaireRH);
        
        return propositionRepository.save(proposition);
    }
}