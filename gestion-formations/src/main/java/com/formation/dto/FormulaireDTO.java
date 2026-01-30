package com.formation.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;

@Data
public class FormulaireDTO {
    private String titre;
    private String description;
    private LocalDateTime dateExpiration;
    private List<Long> formationIds;
}