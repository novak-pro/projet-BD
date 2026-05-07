package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "AnneeAcademique")
@Data
@NoArgsConstructor
public class AnneeAcademique {

    @Id
    @Column(name = "idAnnee")
    private Long idAnnee;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "periode")
    private String periode;

    @Column(name = "created_at")
    private LocalDate createdAt;

    @Column(name = "idAdmin")
    private Long idAdmin;
}
