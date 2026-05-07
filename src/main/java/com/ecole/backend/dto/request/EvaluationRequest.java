package com.ecole.backend.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class EvaluationRequest {
    @NotNull
    private Long matricule;

    @NotNull
    private Long idEpreuve;

    @NotNull
    private Long idCours;

    @NotNull
    private Long idSession;

    private Float note;
    private String appreciation;
    private Long idPers;
}
