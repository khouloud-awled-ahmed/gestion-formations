package com.formation.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.formation.model.ChoixFormation;

@Repository
public interface ChoixFormationRepository extends JpaRepository<ChoixFormation, Long> {
    List<ChoixFormation> findByReponseFormulaireId(Long reponseId);
    List<ChoixFormation> findByFormationId(Long formationId);
}