package com.formation.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.formation.model.Formulaire;

@Repository
public interface FormulaireRepository extends JpaRepository<Formulaire, Long> {
    List<Formulaire> findByPublieTrue();
    List<Formulaire> findByStatut(String statut);
}