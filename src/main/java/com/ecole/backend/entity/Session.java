package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Session")
@Data
@NoArgsConstructor
public class Session {

    @Id
    @Column(name = "idSession")
    private Long idSession;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "description")
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idTrimestre")
    private Trimestre trimestre;

    @Column(name = "idPers")
    private Long idPers;
}
