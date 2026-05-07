package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "Enseignant")
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Enseignant extends Personne {

    @Id
    @Column(name = "idEnseignant")
    private Long idEnseignant;

    @Column(name = "idPers")
    private Long idPers;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idCours")
    private Cours cours;

    @Column(name = "Actif")
    private Boolean actif;

    @Column(name = "idAdmin")
    private Long idAdmin;
}
