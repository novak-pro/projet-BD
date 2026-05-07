package com.ecole.backend.dto.response;

import lombok.Data;

@Data
public class EvaluationResponse {
    private Long idEval;
    private String nomEleve;
    private String prenomEleve;
    private Long matricule;
    private Float note;
    private String appreciation;
    private String cours;
    private String session;
    private Float coefficient;
}
