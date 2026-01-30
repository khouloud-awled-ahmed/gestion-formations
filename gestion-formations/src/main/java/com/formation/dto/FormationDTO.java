package com.formation.dto;

import java.time.LocalDate;
import java.util.List;

import lombok.Data;

@Data
public class FormationDTO {
    private String titre;
    private String description;
    private String categorie;
    private List<String> outilsTechnologies;
    private Integer duree;
    private String niveau;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private Integer capaciteMax;
    private String prerequis;
}