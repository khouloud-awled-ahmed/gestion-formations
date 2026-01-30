package com.formation.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.formation.model.ReponseFormulaire;
import com.formation.model.StatutFormulaire;

@Repository
public interface ReponseFormulaireRepository extends JpaRepository<ReponseFormulaire, Long> {
    List<ReponseFormulaire> findByEmployeId(Long employeId);
    List<ReponseFormulaire> findByFormulaireId(Long formulaireId);
    List<ReponseFormulaire> findByStatut(StatutFormulaire statut);
}