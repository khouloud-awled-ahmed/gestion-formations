package com.formation.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "employes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String matricule;
    
    @Column(nullable = false)
    private String nom;
    
    @Column(nullable = false)
    private String prenom;
    
    @Column(unique = true, nullable = false)
    private String email;
    
    private String telephone;
    private String poste;
    private String departement;
    
    @OneToMany(mappedBy = "employe", cascade = CascadeType.ALL)
    private List<ReponseFormulaire> reponses;
    
    @OneToMany(mappedBy = "employe", cascade = CascadeType.ALL)
    private List<PropositionFormation> propositions;
    
    @OneToMany(mappedBy = "employe", cascade = CascadeType.ALL)
    private List<Inscription> inscriptions;
}