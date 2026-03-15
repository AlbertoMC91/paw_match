package apirest.pawmatch.modelo.entities;

import apirest.pawmatch.modelo.enums.TamanoMascota;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
    name = "mascotas",
    indexes = {
        @Index(name = "idx_mascotas_protectora", columnList = "id_protectora")
    }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Mascota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_mascota")
    private Integer idMascota;

    @ManyToOne
    @JoinColumn(name = "id_protectora", nullable = false)
    private Protectora protectora;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String especie;

    private Integer edad;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TamanoMascota tamano;

    @Column(length = 1000)
    private String descripcion;

    private String foto;

    @Column(nullable = true)
    private Double latitud;

    @Column(nullable = true)
    private Double longitud;
}
