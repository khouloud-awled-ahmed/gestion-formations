package com.formation.dto;

import java.util.List;

import lombok.Data;

@Data
public class PropositionFormationDTO {
    private Long employeId;
    private String titrePropose;
    private String description;
    private String categorie;
    private List<String> outilsPropose;
    private String justification;
    private String objectif;
}