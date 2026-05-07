package com.ecole.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "Messages")
@Data
@NoArgsConstructor
public class Messages {

    @Id
    @Column(name = "idMessages")
    private Long idMessages;

    @Column(name = "idExp_Pers")
    private Long idExpPers;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idParent")
    private Parents parent;

    @Column(name = "objet")
    private String objet;

    @Column(name = "information")
    private String information;

    @Column(name = "type_message")
    private Short typeMessage;

    @Column(name = "AnneeAcade")
    private String anneeAcade;

    @Column(name = "valider")
    private Boolean valider;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
