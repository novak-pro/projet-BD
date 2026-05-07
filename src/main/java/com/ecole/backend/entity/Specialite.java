package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Specialite")
@Data
@NoArgsConstructor
public class Specialite {

    @Id
    @Column(name = "idSpecialite")
    private Long idSpecialite;

    @Column(name = "libelle")
    private String libelle;

    @Column(name = "idAdmin")
    private Long idAdmin;
}
