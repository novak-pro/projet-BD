package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Mode")
@Data
@NoArgsConstructor
public class Mode {

    @Id
    @Column(name = "idMode")
    private Long idMode;

    @Column(name = "libelle")
    private String libelle;

    @Column(name = "information")
    private String information;

    @Column(name = "actif")
    private Boolean actif;

    @Column(name = "idFondateur")
    private Long idFondateur;
}
