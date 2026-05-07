package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "Epreuve")
@Data
@NoArgsConstructor
public class Epreuve {

    @Id
    @Column(name = "idEpreuve")
    private Long idEpreuve;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "urlDoc")
    private String urlDoc;

    @Column(name = "auteur")
    private String auteur;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idNature")
    private NatureEpreuve natureEpreuve;

    @Column(name = "idPers")
    private Long idPers;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
