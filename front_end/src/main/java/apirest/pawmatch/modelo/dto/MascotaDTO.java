package apirest.pawmatch.modelo.dto;

import apirest.pawmatch.modelo.enums.TamanoMascota;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(
        name = "MascotaDTO",
        description = "Datos para actualizar una mascota (solo PROTECTORA propietaria)"
)
public class MascotaDTO {

    @Schema(
            description = "Nombre de la mascota",
            example = "Duna"
    )
    private String nombre;

    @Schema(
            description = "Especie de la mascota",
            example = "Perro"
    )
    private String especie;

    @Schema(
            description = "Edad aproximada de la mascota en años",
            example = "4",
            nullable = true
    )
    private Integer edad;

    @Schema(
            description = "Tamaño de la mascota",
            example = "MEDIANA",
            allowableValues = {"PEQUENA", "MEDIANA", "GRANDE"}
    )
    private TamanoMascota tamano;

    @Schema(
            description = "Descripción adicional de la mascota",
            example = "Tranquila y muy obediente, galgo",
            nullable = true
    )
    private String descripcion;

    @Schema(
            description = "URL o nombre de archivo de la foto",
            example = "https://example.com/duna_actualizada.jpg",
            nullable = true
    )
    private String foto;

    @Schema(
            description = "Latitud de la ubicación",
            example = "40.4170",
            nullable = true
    )
    private Double latitud;

    @Schema(
            description = "Longitud de la ubicación",
            example = "-3.7035",
            nullable = true
    )
    private Double longitud;
}