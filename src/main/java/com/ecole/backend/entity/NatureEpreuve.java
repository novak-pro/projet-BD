package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "NatureEpreuve")
@Data
@NoArgsConstructor
public class NatureEpreuve {

    @Id
    @Column(name = "idNature")
    private Long idNature;

    @Column(name = "libelle")
    private String libelle;

    @Column(name = "description")
    private String description;
}
