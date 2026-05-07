package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Trimestre")
@Data
@NoArgsConstructor
public class Trimestre {

    @Id
    @Column(name = "idTrimes")
    private Long idTrimes;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "periode")
    private String periode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idAca")
    private AnneeAcademique anneeAcademique;

    @Column(name = "idAdmin")
    private Long idAdmin;
}
