package apirest.pawmatch.modelo.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "perfiles_protectoras")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PerfilProtectora {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_perfil")
    private Integer idPerfil;

    @JsonIgnore
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_protectora", nullable = false, unique = true)
    private Protectora protectora;

    private String telefono;
    private String foto;

    @Column(length = 1000)
    private String descripcion;

    private String web;
    private String direccion;
}