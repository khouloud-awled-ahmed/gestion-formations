package com.formation.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "inscriptions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Inscription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private LocalDateTime dateInscription = LocalDateTime.now();
    
    @Enumerated(EnumType.STRING)
    private StatutInscription statut = StatutInscription.EN_ATTENTE;
    
    private LocalDate dateDebut;
    private LocalDate dateFin;
    
    @Column(nullable = false)
    private Boolean presenceConfirmee = false;
    
    @Column(nullable = false)
    private Boolean certificatObtenu = false;
    
    @ManyToOne
    @JoinColumn(name = "employe_id", nullable = false)
    private Employe employe;
    
    @ManyToOne
    @JoinColumn(name = "formation_id", nullable = false)
    private Formation formation;
    
    @OneToOne
    @JoinColumn(name = "choix_formation_id")
    private ChoixFormation choixFormation;
}