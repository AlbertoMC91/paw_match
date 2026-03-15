package apirest.pawmatch.modelo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(description = "Datos para crear o actualizar el perfil de usuario (mi perfil)")
public class PerfilUsuarioUpsertRequestDTO {

    @Schema(example = "+34 633 333 865")
    private String telefono;

    @Schema(example = "https://example.com/mi_foto.jpg")
    private String foto;

    @Size(max = 1000)
    @Schema(example = "Me encantan los perros, tengo experiencia y espacio en casa...")
    private String biografia;
}