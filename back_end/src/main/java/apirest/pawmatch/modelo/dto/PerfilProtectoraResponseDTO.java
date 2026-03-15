package apirest.pawmatch.modelo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema(description = "Perfil público de protectora")
public class PerfilProtectoraResponseDTO {

    private Integer idProtectora;

    @Schema(example = "Protectora Patitas Felices")
    private String nombreProtectora;

    @Schema(example = "+34 600 000 000")
    private String telefono;

    @Schema(example = "https://example.com/foto.jpg")
    private String foto;

    @Schema(example = "Somos una protectora en Madrid especializada en galgos...")
    private String descripcion;

    @Schema(example = "https://miprotectorafeliz.org")
    private String web;

    @Schema(example = "Calle Mejor amigo 123, Madrid")
    private String direccion;
}