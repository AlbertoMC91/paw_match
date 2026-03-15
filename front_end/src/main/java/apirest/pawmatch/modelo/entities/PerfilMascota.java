package apirest.pawmatch.modelo.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "perfiles_mascotas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PerfilMascota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_perfil")
    private Integer idPerfil;

    @OneToOne
    @JoinColumn(name = "id_mascota", nullable = false, unique = true)
    private Mascota mascota;

    @Column(length = 1500)
    private String historia;

    private Boolean vacunado;
    private Boolean esterilizado;

    @Column(length = 1000)
    private String requisitosAdopcion;

    private Boolean sociableConPerros;
    private Boolean sociableConGatos;
    private Boolean sociableConNinos;
}