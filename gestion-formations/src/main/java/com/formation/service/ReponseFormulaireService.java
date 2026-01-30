package com.formation.service;

import com.formation.dto.ChoixFormationDTO;
import com.formation.dto.ReponseFormulaireDTO;
import com.formation.model.*;
import com.formation.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReponseFormulaireService {
    private final ReponseFormulaireRepository reponseRepository;
    private final EmployeRepository employeRepository;
    private final FormulaireRepository formulaireRepository;
    private final FormationRepository formationRepository;
    private final ChoixFormationRepository choixRepository;
    private final InscriptionRepository inscriptionRepository;
    
    public List<ReponseFormulaire> getAllReponses() {
        return reponseRepository.findAll();
    }
    
    public List<ReponseFormulaire> getReponsesByEmployeId(Long employeId) {
        return reponseRepository.findByEmployeId(employeId);
    }
    
    public List<ReponseFormulaire> getReponsesByFormulaireId(Long formulaireId) {
        return reponseRepository.findByFormulaireId(formulaireId);
    }
    
    public ReponseFormulaire getReponseById(Long id) {
        return reponseRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Réponse non trouvée avec l'ID: " + id));
    }
    
    @Transactional
    public ReponseFormulaire soumettreReponse(ReponseFormulaireDTO dto) {
        Employe employe = employeRepository.findById(dto.getEmployeId())
            .orElseThrow(() -> new RuntimeException("Employé non trouvé"));
        
        Formulaire formulaire = formulaireRepository.findById(dto.getFormulaireId())
            .orElseThrow(() -> new RuntimeException("Formulaire non trouvé"));
        
        // Créer la réponse
        ReponseFormulaire reponse = new ReponseFormulaire();
        reponse.setEmploye(employe);
        reponse.setFormulaire(formulaire);
        reponse.setDateReponse(LocalDateTime.now());
        reponse.setStatut(StatutFormulaire.EN_ATTENTE);
        reponse.setCommentaireEmploye(dto.getCommentaireEmploye());
        
        ReponseFormulaire savedReponse = reponseRepository.save(reponse);
        
        // Créer les choix de formation
        if (dto.getChoixFormations() != null && !dto.getChoixFormations().isEmpty()) {
            List<ChoixFormation> choix = dto.getChoixFormations().stream()
                .map(choixDTO -> {
                    Formation formation = formationRepository.findById(choixDTO.getFormationId())
                        .orElseThrow(() -> new RuntimeException("Formation non trouvée"));
                    
                    ChoixFormation choixFormation = new ChoixFormation();
                    choixFormation.setReponseFormulaire(savedReponse);
                    choixFormation.setFormation(formation);
                    choixFormation.setPriorite(choixDTO.getPriorite());
                    choixFormation.setJustification(choixDTO.getJustification());
                    choixFormation.setDateChoix(LocalDateTime.now());
                    choixFormation.setStatut(StatutFormulaire.EN_ATTENTE);
                    
                    return choixFormation;
                })
                .collect(Collectors.toList());
            
            choixRepository.saveAll(choix);
        }
        
        return savedReponse;
    }
    
    @Transactional
    public ReponseFormulaire approuverReponse(Long id, String commentaireRH) {
        ReponseFormulaire reponse = getReponseById(id);
        reponse.setStatut(StatutFormulaire.VALIDE);
        reponse.setCommentaireRH(commentaireRH);
        
        // Créer les inscriptions pour chaque choix approuvé
        List<ChoixFormation> choix = choixRepository.findByReponseFormulaireId(id);
        for (ChoixFormation choixFormation : choix) {
            choixFormation.setStatut(StatutFormulaire.VALIDE);
            
            Inscription inscription = new Inscription();
            inscription.setEmploye(reponse.getEmploye());
            inscription.setFormation(choixFormation.getFormation());
            inscription.setChoixFormation(choixFormation);
            inscription.setDateInscription(LocalDateTime.now());
            inscription.setStatut(StatutInscription.CONFIRMEE);
            inscription.setDateDebut(choixFormation.getFormation().getDateDebut());
            inscription.setDateFin(choixFormation.getFormation().getDateFin());
            
            inscriptionRepository.save(inscription);
        }
        
        return reponseRepository.save(reponse);
    }
    
    @Transactional
    public ReponseFormulaire refuserReponse(Long id, String commentaireRH) {
        ReponseFormulaire reponse = getReponseById(id);
        reponse.setStatut(StatutFormulaire.REFUSE);
        reponse.setCommentaireRH(commentaireRH);
        
        // Refuser tous les choix
        List<ChoixFormation> choix = choixRepository.findByReponseFormulaireId(id);
        for (ChoixFormation choixFormation : choix) {
            choixFormation.setStatut(StatutFormulaire.REFUSE);
        }
        
        return reponseRepository.save(reponse);
    }
}