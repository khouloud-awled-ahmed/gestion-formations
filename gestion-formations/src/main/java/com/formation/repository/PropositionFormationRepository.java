package com.formation.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.formation.model.PropositionFormation;
import com.formation.model.StatutProposition;

@Repository
public interface PropositionFormationRepository extends JpaRepository<PropositionFormation, Long> {
    List<PropositionFormation> findByEmployeId(Long employeId);
    List<PropositionFormation> findByStatut(StatutProposition statut);
}