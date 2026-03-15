package apirest.pawmatch.modelo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "Datos para crear o actualizar el perfil de un usuario")
public class PerfilUsuarioDTO {

    @Schema(description = "Teléfono de contacto", example = "+34 633 333 865")
    private String telefono;

    @Schema(description = "URL de foto / avatar", example = "https://example.com/foto_usuario.jpg")
    private String foto;

    @Schema(description = "Biografía corta", example = "Amante de los animales. Busco adoptar un perro tranquilo.")
    private String biografia;
}