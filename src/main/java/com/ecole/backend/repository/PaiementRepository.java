package com.ecole.backend.repository;

import com.ecole.backend.entity.Paiement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface PaiementRepository extends JpaRepository<Paiement, Long> {
    List<Paiement> findByEleveMatricule(Long matricule);
    List<Paiement> findByAnneeAcademiqueIdAnnee(Long idAnnee);

    @Query("SELECT SUM(p.montant) FROM Paiement p WHERE p.anneeAcademique.idAnnee = :idAnnee")
    Float totalPaiementsParAnnee(Long idAnnee);
}
