package apirest.pawmatch.modelo.dto;

import apirest.pawmatch.modelo.enums.TamanoMascota;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "Datos necesarios para crear una nueva mascota (solo PROTECTORA)")
public class MascotaCreateRequest {

    @NotBlank
    @Schema(
            description = "Nombre de la mascota",
            example = "Duna"
    )
    private String nombre;

    @NotBlank
    @Schema(
            description = "Especie de la mascota",
            example = "Perro"
    )
    private String especie;

    @Schema(
            description = "Edad aproximada de la mascota",
            example = "3"
    )
    private Integer edad;

    @NotNull
    @Schema(
            description = "Tamaño de la mascota",
            example = "MEDIANO"
    )
    private TamanoMascota tamano;

    @Schema(
            description = "Descripción adicional de la mascota, raza",
            example = "Muy cariñosa y sociable, galgo"
    )
    private String descripcion;

    @Schema(
            description = "URL o nombre de archivo de la foto",
            example = "https://example.com/duna.jpg"
    )
    private String foto;

    @Schema(
            description = "Latitud de la ubicación de la mascota",
            example = "40.4168"
    )
    private Double latitud;

    @Schema(
            description = "Longitud de la ubicación de la mascota",
            example = "-3.7038"
    )
    private Double longitud;
}