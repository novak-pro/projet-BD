package com.ecole.backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDate;

@Data
public class EleveRequest {
    @NotBlank(message = "Nom obligatoire")
    private String nom;

    @NotBlank(message = "Prénom obligatoire")
    private String prenom;

    private LocalDate dateNaissance;
    private String lieuNaissance;
    private Short sexe;
    private String langue;
    private Long idVilleNaissance;
    private Long idAdmin;
}
