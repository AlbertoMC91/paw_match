package apirest.pawmatch.modelo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(description = "Datos para crear o actualizar el perfil de una protectora (mi perfil)")
public class PerfilProtectoraUpsertRequestDTO {

    @Schema(example = "+34 600 000 000")
    private String telefono;

    @Schema(example = "https://example.com/foto.jpg")
    private String foto;

    @Size(max = 1000)
    @Schema(example = "Somos una protectora en Madrid especializada en galgos...")
    private String descripcion;

    @Schema(example = "https://miprotectorafeliz.org")
    private String web;

    @Schema(example = "Calle Hombre 123, Madrid")
    private String direccion;
}