package com.formation.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "formations")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Formation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String titre;
    
    @Column(length = 1000)
    private String description;
    
    private String categorie;
    
    @ElementCollection
    @CollectionTable(name = "formation_outils", joinColumns = @JoinColumn(name = "formation_id"))
    @Column(name = "outil")
    private List<String> outilsTechnologies;
    
    private Integer duree;
    private String niveau;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private Integer capaciteMax;
    private String prerequis;
    
    @OneToMany(mappedBy = "formation", cascade = CascadeType.ALL)
    private List<Inscription> inscriptions;
}