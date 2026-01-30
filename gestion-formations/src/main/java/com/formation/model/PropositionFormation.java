package com.formation.model;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "propositions_formation")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PropositionFormation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String titrePropose;
    
    @Column(length = 1000)
    private String description;
    
    private String categorie;
    
    @ElementCollection
    @CollectionTable(name = "proposition_outils", joinColumns = @JoinColumn(name = "proposition_id"))
    @Column(name = "outil")
    private List<String> outilsPropose;
    
    @Column(length = 1000)
    private String justification;
    
    private String objectif;
    
    @Column(nullable = false)
    private LocalDateTime dateProposition = LocalDateTime.now();
    
    @Enumerated(EnumType.STRING)
    private StatutProposition statut = StatutProposition.EN_ATTENTE;
    
    @Column(length = 1000)
    private String commentaireRH;
    
    @ManyToOne
    @JoinColumn(name = "employe_id", nullable = false)
    private Employe employe;
    
    @ManyToOne
    @JoinColumn(name = "formation_id")
    private Formation formation;
}