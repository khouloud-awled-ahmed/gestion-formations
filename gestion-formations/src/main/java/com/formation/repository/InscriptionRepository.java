package com.formation.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.formation.model.Inscription;
import com.formation.model.StatutInscription;

@Repository
public interface InscriptionRepository extends JpaRepository<Inscription, Long> {
    List<Inscription> findByEmployeId(Long employeId);
    List<Inscription> findByFormationId(Long formationId);
    List<Inscription> findByStatut(StatutInscription statut);
}