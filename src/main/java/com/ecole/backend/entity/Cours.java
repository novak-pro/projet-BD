package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Cours")
@Data
@NoArgsConstructor
public class Cours {

    @Id
    @Column(name = "idCours")
    private Long idCours;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "note")
    private Float note;

    @Column(name = "coefficient")
    private Float coefficient;

    @Column(name = "description")
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idClasse")
    private Classe classe;

    @Column(name = "actif")
    private Boolean actif;

    @Column(name = "idAdmin")
    private Long idAdmin;
}
