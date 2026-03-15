package apirest.pawmatch.modelo.dto;

import apirest.pawmatch.modelo.enums.Rol;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema(
        name = "AuthResponse",
        description = "Respuesta tras login o registro correcto"
)
public class AuthResponse {

    @Schema(
            description = "Token JWT para autenticación",
            example = "eyJhbGciOiJIUzI1NiJ9..."
    )
    private String token;

    @Schema(
            description = "Rol de la cuenta autenticada",
            example = "USER"
    )
    private Rol rol;

    @Schema(
            description = "ID de la cuenta",
            example = "1"
    )
    private Integer idCuenta;

    @Schema(
            description = "ID del usuario (solo si rol = USER)",
            example = "3",
            nullable = true
    )
    private Integer idUsuario;

    @Schema(
            description = "ID de la protectora (solo si rol = PROTECTORA)",
            example = "2",
            nullable = true
    )
    private Integer idProtectora;
}