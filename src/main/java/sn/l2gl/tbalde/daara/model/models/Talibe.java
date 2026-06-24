package sn.l2gl.tbalde.daara.model.models;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "talibes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Talibe {
    @Id
    @Column(length = 200, unique = true)
    private String matricule; // clé saisie
    @Column(length = 200, nullable = false)
    private String prenom;
    @Column(length = 200, nullable = false)
    private String nom;
    @Column(name = "date_naissance", nullable = false)
    private LocalDate dateNaissance;
    @Column(name = "nom_tuteur", length = 200, nullable = false)
    private String nomTuteur;
    @Column(name = "telephone_tuteur", length = 15, nullable = false)
    private String telephoneTuteur;

    @ManyToOne(optional = false) // un talibé appartient à 1 classe
    @JoinColumn(name = "code_classe")
    private Classe classe;
}
