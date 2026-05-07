package com.ecole.backend.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDate;

@Data
public class PaiementRequest {
    @NotNull(message = "Matricule obligatoire")
    private Long matricule;

    @NotNull(message = "Montant obligatoire")
    private Float montant;

    private Long idAca;
    private Long idMode;
    private String commentaire;
    private String operationId;
    private LocalDate datePaie;
    private Long idPers;
}
