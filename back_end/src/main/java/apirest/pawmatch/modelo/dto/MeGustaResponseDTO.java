package apirest.pawmatch.modelo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Schema(
        name = "MeGustaResponse",
        description = "Representa un favorito (me gusta) que un usuario ha dado a una mascota"
)
public class MeGustaResponseDTO {

    @Schema(
            description = "Identificador único del me gusta",
            example = "42"
    )
    private Integer idMeGusta;

    @Schema(
            description = "Identificador de la mascota marcada como favorita",
            example = "10"
    )
    private Integer idMascota;

    @Schema(
            description = "Nombre de la mascota",
            example = "Duna"
    )
    private String nombreMascota;

    @Schema(
            description = "URL o nombre del archivo de la foto de la mascota",
            example = "duna.jpg"
    )
    private String fotoMascota;

    @Schema(
            description = "Fecha y hora en la que el usuario dio me gusta a la mascota",
            example = "2026-01-28T20:45:12"
    )
    private LocalDateTime fecha;
}