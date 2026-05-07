package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "Rapport")
@Data
@NoArgsConstructor
public class Rapport {

    @Id
    @Column(name = "idRap")
    private Long idRap;

    @Column(name = "libelle")
    private String libelle;

    @Column(name = "points")
    private Integer points;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "matricule")
    private Eleve eleve;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idAca")
    private AnneeAcademique anneeAcademique;

    @Column(name = "commentaire")
    private String commentaire;

    @Column(name = "event_date")
    private LocalDate eventDate;

    @Column(name = "idPers")
    private Long idPers;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
