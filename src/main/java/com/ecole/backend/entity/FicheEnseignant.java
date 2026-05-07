package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "FicheEnseignant")
@Data
@NoArgsConstructor
public class FicheEnseignant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idRap")
    private Long idRap;

    @Column(name = "idEnseignant")
    private Long idEnseignant;

    @Column(name = "libelle")
    private String libelle;

    @Column(name = "points")
    private Integer points;

    @Column(name = "idAdministratif")
    private Long idAdministratif;

    @Column(name = "idAca")
    private Long idAca;

    @Column(name = "commentaire")
    private String commentaire;

    @Column(name = "event_date")
    private LocalDate eventDate;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
