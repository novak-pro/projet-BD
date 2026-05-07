package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "VilleNaissance")
@Data
@NoArgsConstructor
public class VilleNaissance {

    @Id
    @Column(name = "idVille")
    private Long idVille;

    @Column(name = "libelle")
    private String libelle;

    @Column(name = "actif")
    private Boolean actif;
}
