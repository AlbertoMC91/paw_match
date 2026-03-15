package apirest.pawmatch.modelo.entities;

import java.time.LocalDateTime;

import apirest.pawmatch.modelo.enums.TipoNotificacion;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
    name = "notificaciones",
    indexes = {
        @Index(name = "idx_notificaciones_protectora", columnList = "id_protectora"),
        @Index(name = "idx_notificaciones_usuario", columnList = "id_usuario"),
        @Index(name = "idx_notificaciones_leida", columnList = "leida"),
        @Index(name = "idx_notificaciones_protectora_leida", columnList = "id_protectora, leida"),
        @Index(name = "idx_notificaciones_usuario_leida", columnList = "id_usuario, leida")
    }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Notificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_notificacion")
    private Integer idNotificacion;

    // Puede ser null si la notificación es para USER
    @ManyToOne
    @JoinColumn(name = "id_protectora", nullable = true)
    private Protectora protectora;

    // Puede ser null si la notificación es para PROTECTORA
    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable = true)
    private Usuario usuario;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoNotificacion tipo;

    @Column(nullable = false, length = 500)
    private String mensaje;

    @Column(nullable = false)
    private boolean leida = false;

    @Column(nullable = false)
    private LocalDateTime fecha;
}