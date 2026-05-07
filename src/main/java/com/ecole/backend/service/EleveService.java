package com.ecole.backend.service;

import com.ecole.backend.dto.request.EleveRequest;
import com.ecole.backend.dto.response.EleveResponse;
import java.util.List;

public interface EleveService {
    List<EleveResponse> getAllEleves();
    EleveResponse getEleveByMatricule(Long matricule);
    EleveResponse createEleve(EleveRequest request);
    EleveResponse updateEleve(Long matricule, EleveRequest request);
    void deleteEleve(Long matricule);
}
