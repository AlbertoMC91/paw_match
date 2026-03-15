package apirest.pawmatch.modelo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Datos para crear o actualizar el perfil de una protectora")
public class PerfilProtectoraDTO {

    @Schema(description = "Teléfono de contacto", example = "+34 600 123 456")
    private String telefono;

    @Schema(description = "URL de foto / avatar", example = "https://example.com/foto_protectora.jpg")
    private String foto;

    @Schema(description = "Descripción de la protectora", example = "Somos una protectora sin ánimo de lucro...")
    private String descripcion;

    @Schema(description = "Página web", example = "https://protectora-ejemplo.org")
    private String web;

    @Schema(description = "Dirección física", example = "Calle Ejemplo 123, Madrid")
    private String direccion;
}