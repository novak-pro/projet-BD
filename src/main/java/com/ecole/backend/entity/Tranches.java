package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Tranches")
@Data
@NoArgsConstructor
public class Tranches {

    @Id
    @Column(name = "idTranche")
    private Long idTranche;

    @Column(name = "libelle")
    private String libelle;

    @Column(name = "montant")
    private Float montant;

    @Column(name = "delai_mois")
    private String delaiMois;

    @Column(name = "delai_jour")
    private String delaiJour;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idScolarite")
    private Scolarite scolarite;

    @Column(name = "actif")
    private Boolean actif;

    @Column(name = "idFondateur")
    private Long idFondateur;
}
