package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Quartier")
@Data
@NoArgsConstructor
public class Quartier {

    @Id
    @Column(name = "idQuartier")
    private Long idQuartier;

    @Column(name = "libelle")
    private String libelle;

    @Column(name = "description")
    private String description;
}
