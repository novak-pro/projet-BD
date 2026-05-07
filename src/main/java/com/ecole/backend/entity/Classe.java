package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Classe")
@Data
@NoArgsConstructor
public class Classe {

    @Id
    @Column(name = "idClasse")
    private Long idClasse;

    @Column(name = "libelle")
    private String libelle;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idCycle")
    private Cycle cycle;

    @Column(name = "idAdmin")
    private Long idAdmin;
}
