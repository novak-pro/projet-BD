package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "EmploiDuTemps")
@Data
@NoArgsConstructor
public class EmploiDuTemps {

    @Id
    @Column(name = "idTemps")
    private Long idTemps;

    @Column(name = "jour")
    private String jour;

    @Column(name = "heure")
    private String heure;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idClasse")
    private Classe classe;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idCours")
    private Cours cours;

    @Column(name = "idAdmin")
    private Long idAdmin;
}
