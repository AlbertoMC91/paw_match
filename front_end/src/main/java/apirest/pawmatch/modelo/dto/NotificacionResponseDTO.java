package apirest.pawmatch.modelo.dto;

import apirest.pawmatch.modelo.enums.TipoNotificacion;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Schema(
        name = "NotificacionResponseDTO",
        description = "Notificación enviada a un usuario o protectora"
)
public class NotificacionResponseDTO {

    @Schema(
            description = "ID de la notificación",
            example = "12"
    )
    private Integer idNotificacion;

    @Schema(
            description = "Tipo de notificación",
            example = "NUEVO_MENSAJE"
    )
    private TipoNotificacion tipo;

    @Schema(
            description = "Mensaje de la notificación",
            example = "Nuevo mensaje sobre Duna"
    )
    private String mensaje;

    @Schema(
            description = "Indica si la notificación ha sido leída",
            example = "false"
    )
    private boolean leida;

    @Schema(
            description = "Fecha y hora de creación de la notificación",
            example = "2026-01-28T21:15:30"
    )
    private LocalDateTime fecha;
}