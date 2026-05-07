package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Discipline")
@Data
@NoArgsConstructor
public class Discipline {

    @Id
    @Column(name = "ID")
    private Long id;

    @Column(name = "libelle")
    private String libelle;

    @Column(name = "points")
    private Integer points;
}
