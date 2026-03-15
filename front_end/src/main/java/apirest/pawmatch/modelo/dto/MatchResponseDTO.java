package apirest.pawmatch.modelo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Schema(
        name = "MatchResponse",
        description = """
                Representa un match entre un usuario y una mascota.
                
                El match siempre lo inicia el USER.
                La PROTECTORA recibe el match y puede marcarlo como leído.
                """
)
public class MatchResponseDTO {

    @Schema(
            description = "ID único del match",
            example = "12"
    )
    private Integer idMatch;

    @Schema(
            description = "Fecha y hora en la que se creó el match",
            example = "2026-01-28T19:45:30"
    )
    private LocalDateTime fechaMatch;

    @Schema(
            description = """
                    Indica si el match ha sido leído por la protectora.
                    - false: nuevo / no leído
                    - true: ya revisado
                    """
    )
    private boolean leido;

    @Schema(
            description = "ID de la mascota con la que se ha hecho match",
            example = "5"
    )
    private Integer idMascota;

    @Schema(
            description = "Nombre de la mascota",
            example = "Duna"
    )
    private String nombreMascota;

    @Schema(
            description = "Foto principal de la mascota",
            example = "https://example.com/duna.jpg"
    )
    private String fotoMascota;

    @Schema(
            description = "ID del usuario que ha hecho el match",
            example = "3"
    )
    private Integer idUsuario;

    @Schema(
            description = "Nombre del usuario",
            example = "Carlos Pérez"
    )
    private String nombreUsuario;

    @Schema(
            description = "Correo electrónico del usuario",
            example = "carlos@pawmatch.com"
    )
    private String correoUsuario;
}