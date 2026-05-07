package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Salle")
@Data
@NoArgsConstructor
public class Salle {

    @Id
    @Column(name = "idSalle")
    private Long idSalle;

    @Column(name = "libelle")
    private String libelle;

    @Column(name = "position")
    private String position;

    @Column(name = "surface")
    private String surface;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idClasse")
    private Classe classe;

    @Column(name = "actif")
    private Boolean actif;

    @Column(name = "idAdmin")
    private Long idAdmin;
}
