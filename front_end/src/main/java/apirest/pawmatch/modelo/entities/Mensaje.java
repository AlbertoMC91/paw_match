package apirest.pawmatch.modelo.entities;

import java.time.LocalDateTime;

import apirest.pawmatch.modelo.enums.EmisorMensaje;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
    name = "mensajes",
    indexes = {
        @Index(name = "idx_mensajes_match", columnList = "id_match"),
        @Index(name = "idx_mensajes_fecha", columnList = "fecha_envio"),
        @Index(name = "idx_mensajes_match_leido", columnList = "id_match, leido")
    }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Mensaje {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_mensaje")
    private Integer idMensaje;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_match", nullable = false)
    private Match match;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EmisorMensaje emisor;

    @Column(nullable = false, length = 1000)
    private String texto;

    @Column(name = "fecha_envio", nullable = false)
    private LocalDateTime fechaEnvio;

    @Column(nullable = false)
    private boolean leido = false;
}