package apirest.pawmatch.modelo.dto;

import apirest.pawmatch.modelo.enums.EmisorMensaje;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Schema(
        name = "MensajeResponseDTO",
        description = "Mensaje enviado o recibido dentro de un chat (match)"
)
public class MensajeResponseDTO {

    @Schema(
            description = "ID del mensaje",
            example = "100"
    )
    private Integer idMensaje;

    @Schema(
            description = "ID del match al que pertenece el mensaje",
            example = "12"
    )
    private Integer idMatch;

    @Schema(
            description = "Emisor del mensaje",
            example = "USER",
            allowableValues = {"USER", "PROTECTORA"}
    )
    private EmisorMensaje emisor;

    @Schema(
            description = "Contenido del mensaje",
            example = "Hola, ¿sigue disponible la mascota?"
    )
    private String texto;

    @Schema(
            description = "Fecha y hora de envío",
            example = "2026-01-28T20:15:30"
    )
    private LocalDateTime fechaEnvio;

    @Schema(
            description = "Indica si el mensaje ha sido leído por el receptor",
            example = "false"
    )
    private boolean leido;
}