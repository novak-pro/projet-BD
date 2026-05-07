package com.ecole.backend.dto.response;

import lombok.Data;

@Data
public class DashboardResponse {
    private Long totalEleves;
    private Long totalEnseignants;
    private Long totalClasses;
    private Float totalPaiements;
    private Long elevesActifs;
}
