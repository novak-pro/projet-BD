package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "Evaluation")
@Data
@NoArgsConstructor
public class Evaluation {

    @Id
    @Column(name = "idEval")
    private Long idEval;

    @Column(name = "note")
    private Float note;

    @Column(name = "appreciation")
    private String appreciation;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "matricule")
    private Eleve eleve;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idEpreuve")
    private Epreuve epreuve;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idCours")
    private Cours cours;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idSession")
    private Session session;

    @Column(name = "idPers")
    private Long idPers;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
