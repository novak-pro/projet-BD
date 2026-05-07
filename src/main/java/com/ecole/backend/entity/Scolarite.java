package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Scolarite")
@Data
@NoArgsConstructor
public class Scolarite {

    @Id
    @Column(name = "idScolarite")
    private Long idScolarite;

    @Column(name = "inscription")
    private Float inscription;

    @Column(name = "pension")
    private Float pension;

    @Column(name = "nbreTranche")
    private Short nbreTranche;

    @Column(name = "description")
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idCycle")
    private Cycle cycle;

    @Column(name = "idFondateur")
    private Long idFondateur;
}
