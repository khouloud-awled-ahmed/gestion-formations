package com.formation.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "reponses_formulaire")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReponseFormulaire {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private LocalDateTime dateReponse = LocalDateTime.now();
    
    @Enumerated(EnumType.STRING)
    private StatutFormulaire statut = StatutFormulaire.EN_ATTENTE;
    
    @Column(length = 1000)
    private String commentaireEmploye;
    
    @Column(length = 1000)
    private String commentaireRH;
    
    @ManyToOne
    @JoinColumn(name = "employe_id", nullable = false)
    private Employe employe;
    
    @ManyToOne
    @JoinColumn(name = "formulaire_id", nullable = false)
    private Formulaire formulaire;
    
    @OneToMany(mappedBy = "reponseFormulaire", cascade = CascadeType.ALL)
    private List<ChoixFormation> choixFormations;
}