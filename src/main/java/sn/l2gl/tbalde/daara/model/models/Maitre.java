package sn.l2gl.tbalde.daara.model.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "maitres")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
public class Maitre {
    @Id()
    @Column(name = "matricule", length = 15, nullable = false, unique = true)
    private String matricule;
    @Column(name = "nom_complet", length = 100, nullable = false)
    private String nomComplet;
    @Column(name = "telephone", length = 20, nullable = false)
    private String telephone;

}
