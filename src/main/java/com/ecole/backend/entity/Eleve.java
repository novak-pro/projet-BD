package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "Eleve")
@Data
@NoArgsConstructor
public class Eleve {

    @Id
    @Column(name = "matricule")
    private Long matricule;

    @Column(name = "nom", nullable = false)
    private String nom;

    @Column(name = "prenom", nullable = false)
    private String prenom;

    @Column(name = "dateNaissance")
    private LocalDate dateNaissance;

    @Column(name = "lieuNaissance")
    private String lieuNaissance;

    @Column(name = "sexe")
    private Short sexe;

    @Column(name = "langue")
    private String langue;

    @Column(name = "photoURL")
    private String photoURL;

    @Column(name = "actif")
    private Boolean actif;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idVilleNaissance")
    private VilleNaissance villeNaissance;

    @Column(name = "idAdmin")
    private Long idAdmin;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
