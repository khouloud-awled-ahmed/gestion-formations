package com.formation.dto;

import lombok.Data;

@Data
public class ChoixFormationDTO {
    private Long formationId;
    private Integer priorite;
    private String justification;
}