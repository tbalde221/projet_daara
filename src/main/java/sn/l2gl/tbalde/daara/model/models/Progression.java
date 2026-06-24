package sn.l2gl.tbalde.daara.model.models;

import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "progressions")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Progression {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_progression")
    private Long id;

    @Column(length = 100, nullable = false)
    private String sourate;
    @Column(name = "nombre_versets", nullable = false)
    private Integer nombreVersets;
    @Column(name = "date_evaluation", nullable = false)
    private LocalDate dateEvaluation;
    @Column(nullable = false)
    private String appreciation;
    @ManyToOne
    @JoinColumn(name = "matricule_talibe")
    private Talibe talibe;
}
