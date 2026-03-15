package apirest.pawmatch.modelo.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
    name = "protectoras",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"correo"})
    }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Protectora {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_protectora")
    private Integer idProtectora;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false, unique = true)
    private String correo;

    @JsonIgnore
    @OneToMany(mappedBy = "protectora", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Mascota> mascotas = new ArrayList<>();
}