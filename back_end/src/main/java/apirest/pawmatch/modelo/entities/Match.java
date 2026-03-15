package apirest.pawmatch.modelo.entities;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
    name = "matches",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"id_usuario", "id_mascota"})
    },
    indexes = {
        @Index(name = "idx_matches_usuario", columnList = "id_usuario"),
        @Index(name = "idx_matches_mascota", columnList = "id_mascota")
    }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_match")
    private Integer idMatch;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_mascota", nullable = false)
    private Mascota mascota;

    @Column(name = "fecha_match", nullable = false)
    private LocalDateTime fechaMatch;

    @Column(name = "leido", nullable = false)
    private boolean leido = false;
}