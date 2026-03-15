package apirest.pawmatch.modelo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema(description = "Perfil de usuario devuelto por la API")
public class PerfilUsuarioResponseDTO {

    @Schema(description = "ID del perfil", example = "1")
    private Integer idPerfil;

    @Schema(description = "ID del usuario", example = "3")
    private Integer idUsuario;

    @Schema(description = "Nombre del usuario", example = "Alberto")
    private String nombreUsuario;

    @Schema(description = "Teléfono", example = "+34 633 333 865")
    private String telefono;

    @Schema(description = "Foto (URL)", example = "https://example.com/foto_usuario.jpg")
    private String foto;

    @Schema(description = "Biografía", example = "Amante de los animales...")
    private String biografia;
}