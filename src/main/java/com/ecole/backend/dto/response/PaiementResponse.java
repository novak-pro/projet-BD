package com.ecole.backend.dto.response;

import lombok.Data;
import java.time.LocalDate;

@Data
public class PaiementResponse {
    private Long idPaie;
    private String nomEleve;
    private String prenomEleve;
    private Long matricule;
    private Float montant;
    private LocalDate datePaie;
    private String modePaiement;
    private String commentaire;
    private String anneeAcademique;
}
