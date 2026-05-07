package com.ecole.backend.service;

import com.ecole.backend.dto.request.PaiementRequest;
import com.ecole.backend.dto.response.PaiementResponse;
import java.util.List;

public interface PaiementService {
    List<PaiementResponse> getAllPaiements();
    List<PaiementResponse> getPaiementsByEleve(Long matricule);
    PaiementResponse createPaiement(PaiementRequest request);
    Float getTotalPaiements(Long idAnnee);
}
