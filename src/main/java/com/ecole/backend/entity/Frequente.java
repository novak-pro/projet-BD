package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "Frequente")
@Data
@NoArgsConstructor
public class Frequente {

    @Id
    @Column(name = "idFrequente")
    private Long idFrequente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idSalle")
    private Salle salle;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idAcademi")
    private AnneeAcademique anneeAcademique;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "matricule")
    private Eleve eleve;

    @Column(name = "commentaire")
    private String commentaire;

    @Column(name = "idAdmin")
    private Long idAdmin;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
