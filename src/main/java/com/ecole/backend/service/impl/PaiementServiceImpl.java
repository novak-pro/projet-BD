package com.ecole.backend.service.impl;

import com.ecole.backend.dto.request.PaiementRequest;
import com.ecole.backend.dto.response.PaiementResponse;
import com.ecole.backend.entity.*;
import com.ecole.backend.exception.ResourceNotFoundException;
import com.ecole.backend.repository.*;
import com.ecole.backend.service.PaiementService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaiementServiceImpl implements PaiementService {

    private final PaiementRepository paiementRepository;
    private final EleveRepository eleveRepository;
    private final AnneeAcademiqueRepository anneeAcademiqueRepository;
    private final ModeRepository modeRepository;

    @Override
    public List<PaiementResponse> getAllPaiements() {
        return paiementRepository.findAll()
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public List<PaiementResponse> getPaiementsByEleve(Long matricule) {
        return paiementRepository.findByEleveMatricule(matricule)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public PaiementResponse createPaiement(PaiementRequest request) {
        Paiement p = new Paiement();
        Eleve eleve = eleveRepository.findById(request.getMatricule())
                .orElseThrow(() -> new ResourceNotFoundException("Élève non trouvé"));
        p.setEleve(eleve);
        p.setMontant(request.getMontant());
        p.setCommentaire(request.getCommentaire());
        p.setOperationId(request.getOperationId());
        p.setDatePaie(request.getDatePaie());
        p.setIdPers(request.getIdPers());

        if (request.getIdAca() != null) {
            AnneeAcademique annee = anneeAcademiqueRepository.findById(request.getIdAca())
                    .orElseThrow(() -> new ResourceNotFoundException("Année académique non trouvée"));
            p.setAnneeAcademique(annee);
        }
        if (request.getIdMode() != null) {
            Mode mode = modeRepository.findById(request.getIdMode())
                    .orElseThrow(() -> new ResourceNotFoundException("Mode de paiement non trouvé"));
            p.setMode(mode);
        }
        return toResponse(paiementRepository.save(p));
    }

    @Override
    public Float getTotalPaiements(Long idAnnee) {
        Float total = paiementRepository.totalPaiementsParAnnee(idAnnee);
        return total != null ? total : 0f;
    }

    private PaiementResponse toResponse(Paiement p) {
        PaiementResponse r = new PaiementResponse();
        r.setIdPaie(p.getIdPaie());
        r.setMontant(p.getMontant());
        r.setDatePaie(p.getDatePaie());
        r.setCommentaire(p.getCommentaire());
        if (p.getEleve() != null) {
            r.setNomEleve(p.getEleve().getNom());
            r.setPrenomEleve(p.getEleve().getPrenom());
            r.setMatricule(p.getEleve().getMatricule());
        }
        if (p.getMode() != null) r.setModePaiement(p.getMode().getLibelle());
        if (p.getAnneeAcademique() != null) r.setAnneeAcademique(p.getAnneeAcademique().getLibelle());
        return r;
    }
}
