package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Residents")
@Data
@NoArgsConstructor
public class Residents {

    @Id
    @Column(name = "idResi")
    private Long idResi;

    @Column(name = "idPers")
    private Long idPers;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idQuartier")
    private Quartier quartier;

    @Column(name = "description")
    private String description;

    @Column(name = "idAdmin")
    private Long idAdmin;
}
