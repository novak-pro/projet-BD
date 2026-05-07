package com.ecole.backend.dto.response;

import lombok.Data;
import java.time.LocalDate;

@Data
public class EleveResponse {
    private Long matricule;
    private String nom;
    private String prenom;
    private LocalDate dateNaissance;
    private String lieuNaissance;
    private Short sexe;
    private String langue;
    private String photoURL;
    private Boolean actif;
    private String villeNaissance;
}
