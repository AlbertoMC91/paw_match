package apirest.pawmatch.modelo.entities;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
    name = "me_gusta",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"id_usuario", "id_mascota"})
    },
    indexes = {
        @Index(name = "idx_megusta_usuario", columnList = "id_usuario"),
        @Index(name = "idx_megusta_mascota", columnList = "id_mascota")
    }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MeGusta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_megusta")
    private Integer idMeGusta;

    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = false)
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "id_mascota", nullable = false)
    private Mascota mascota;

    @Column(nullable = false)
    private LocalDateTime fecha = LocalDateTime.now();
}
