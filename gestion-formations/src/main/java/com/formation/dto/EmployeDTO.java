package com.formation.dto;

import lombok.Data;

@Data
public class EmployeDTO {
    private String matricule;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private String poste;
    private String departement;
}