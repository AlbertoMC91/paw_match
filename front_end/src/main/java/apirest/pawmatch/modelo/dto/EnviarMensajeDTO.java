package apirest.pawmatch.modelo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Schema(
        name = "EnviarMensajeDTO",
        description = "Datos necesarios para enviar un mensaje dentro de un match"
)
public class EnviarMensajeDTO {

    @Schema(
            description = "Texto del mensaje",
            example = "Hola, me gustaría saber más sobre Duna"
    )
    @NotBlank
    private String texto;
}