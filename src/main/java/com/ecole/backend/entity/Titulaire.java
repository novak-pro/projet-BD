package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "Titulaire")
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Titulaire extends Personne {

    @Id
    @Column(name = "idTitulaire")
    private Long idTitulaire;

    @Column(name = "idPers")
    private Long idPers;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idSalle")
    private Salle salle;

    @Column(name = "actif")
    private Boolean actif;

    @Column(name = "idAdmin")
    private Long idAdmin;
}
