package apirest.pawmatch.modelo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema(
        name = "NotificacionesCountDTO",
        description = "Número de notificaciones no leídas"
)
public class NotificacionesCountDTO {

    @Schema(
            description = "Cantidad de notificaciones pendientes de leer",
            example = "3"
    )
    private long count;
}