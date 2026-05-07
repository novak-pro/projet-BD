package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "Justificatifs")
@Data
@NoArgsConstructor
public class Justificatifs {

    @Id
    @Column(name = "ID")
    private Long id;

    @Column(name = "idRapport")
    private Long idRapport;

    @Column(name = "commentaire")
    private String commentaire;

    @Column(name = "idDirecteur")
    private Long idDirecteur;

    @Column(name = "urlDoc")
    private String urlDoc;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
