package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Cycle")
@Data
@NoArgsConstructor
public class Cycle {

    @Id
    @Column(name = "idCycle")
    private Long idCycle;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "description")
    private String description;

    @Column(name = "idAdmin")
    private Long idAdmin;
}
