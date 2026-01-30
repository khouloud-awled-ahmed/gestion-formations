package com.formation.dto;

import lombok.Data;
import java.util.List;

@Data
public class ReponseFormulaireDTO {
    private Long employeId;
    private Long formulaireId;
    private String commentaireEmploye;
    private List<ChoixFormationDTO> choixFormations;
}