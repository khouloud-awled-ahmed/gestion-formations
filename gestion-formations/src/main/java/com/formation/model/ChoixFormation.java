package com.formation.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "choix_formations")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChoixFormation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Integer priorite;
    
    @Column(length = 1000)
    private String justification;
    
    @Column(nullable = false)
    private LocalDateTime dateChoix = LocalDateTime.now();
    
    @Enumerated(EnumType.STRING)
    private StatutFormulaire statut = StatutFormulaire.EN_ATTENTE;
    
    @ManyToOne
    @JoinColumn(name = "reponse_formulaire_id", nullable = false)
    private ReponseFormulaire reponseFormulaire;
    
    @ManyToOne
    @JoinColumn(name = "formation_id", nullable = false)
    private Formation formation;
    
    @OneToOne(mappedBy = "choixFormation", cascade = CascadeType.ALL)
    private Inscription inscription;
}