package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "Paiement")
@Data
@NoArgsConstructor
public class Paiement {

    @Id
    @Column(name = "idPaie")
    private Long idPaie;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "matricule")
    private Eleve eleve;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idAca")
    private AnneeAcademique anneeAcademique;

    @Column(name = "montant")
    private Float montant;

    @Column(name = "url")
    private String url;

    @Column(name = "comentaire")
    private String commentaire;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idMode")
    private Mode mode;

    @Column(name = "operation_ID")
    private String operationId;

    @Column(name = "idPers")
    private Long idPers;

    @Column(name = "datePaie")
    private LocalDate datePaie;

    @Column(name = "dateEnregistrer")
    private LocalDateTime dateEnregistrer;
}
