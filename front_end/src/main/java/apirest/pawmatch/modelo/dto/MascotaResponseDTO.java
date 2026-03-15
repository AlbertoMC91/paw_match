package apirest.pawmatch.modelo.dto;

import apirest.pawmatch.modelo.enums.TamanoMascota;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema(
        name = "MascotaResponseDTO",
        description = "Datos completos de una mascota devueltos por la API"
)
public class MascotaResponseDTO {

    @Schema(
            description = "ID de la mascota",
            example = "1"
    )
    private Integer idMascota;

    @Schema(
            description = "ID de la protectora propietaria",
            example = "10"
    )
    private Integer idProtectora;

    @Schema(
            description = "Nombre de la protectora",
            example = "Protectora Patitas Felices"
    )
    private String nombreProtectora;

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
            example = "3",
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
            example = "Muy cariñosa y sociable, galgo",
            nullable = true
    )
    private String descripcion;

    @Schema(
            description = "URL de la foto de la mascota",
            example = "https://example.com/duna.jpg",
            nullable = true
    )
    private String foto;

    @Schema(
            description = "Latitud de la ubicación",
            example = "40.4168",
            nullable = true
    )
    private Double latitud;

    @Schema(
            description = "Longitud de la ubicación",
            example = "-3.7038",
            nullable = true
    )
    private Double longitud;
}