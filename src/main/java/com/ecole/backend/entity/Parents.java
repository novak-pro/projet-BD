package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "Parents")
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Parents extends Personne {

    @Id
    @Column(name = "idParent")
    private Long idParent;

    @Column(name = "idPers")
    private Long idPers;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "matricule")
    private Eleve eleve;

    @Column(name = "idAdmin")
    private Long idAdmin;
}
