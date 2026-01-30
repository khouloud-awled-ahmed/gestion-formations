package com.formation.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "formulaires")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Formulaire {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String titre;
    
    @Column(length = 1000)
    private String description;
    
    @Column(nullable = false)
    private LocalDateTime dateCreation = LocalDateTime.now();
    
    private LocalDateTime dateExpiration;
    
    private String statut;
    
    @Column(nullable = false)
    private Boolean publie = false;
    
    @ManyToMany
    @JoinTable(
        name = "formulaire_formations",
        joinColumns = @JoinColumn(name = "formulaire_id"),
        inverseJoinColumns = @JoinColumn(name = "formation_id")
    )
    private List<Formation> formations;
    
    @OneToMany(mappedBy = "formulaire", cascade = CascadeType.ALL)
    private List<ReponseFormulaire> reponses;
}