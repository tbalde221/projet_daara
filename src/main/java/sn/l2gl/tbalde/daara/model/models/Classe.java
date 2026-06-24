package sn.l2gl.tbalde.daara.model.models;

import jakarta.persistence.*;
import lombok.*;
import sn.l2gl.tbalde.daara.enums.Niveau;

@Entity
@Table(name = "classes")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Classe {
    @Id
    @Column(name = "code_classe", length = 50, nullable = false)
    private String codeClasse;
    @Column(length = 200, nullable = false)
    private String libelle;
    @Column(nullable = false)
    private Niveau niveau;
    @ManyToOne(optional = false)
    @JoinColumn(name = "matricule_maitre")
    private Maitre maitre;

}
