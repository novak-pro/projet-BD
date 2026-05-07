package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "Livres")
@Data
@NoArgsConstructor
public class Livres {

    @Id
    @Column(name = "idLivre")
    private Long idLivre;

    @Column(name = "titre")
    private String titre;

    @Column(name = "auteurs")
    private String auteurs;

    @Column(name = "prix")
    private Float prix;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idSpecialite")
    private Specialite specialite;

    @Column(name = "edition")
    private String edition;

    @Column(name = "annee_parution")
    private LocalDate anneeParution;

    @Column(name = "totalCopie")
    private Short totalCopie;

    @Column(name = "idAdmin")
    private Long idAdmin;
}
