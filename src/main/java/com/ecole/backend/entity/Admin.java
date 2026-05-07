package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

@Entity
@Table(name = "Admin")
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Admin extends Personne {

    @Id
    @Column(name = "ID")
    private Long id;

    @Column(name = "typeAdmin", nullable = false)
    private Short typeAdmin;

    @Column(name = "actif")
    private Boolean actif;
}
