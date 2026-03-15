package apirest.pawmatch.modelo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
@Schema(
        name = "LoginRequest",
        description = "Datos necesarios para iniciar sesión"
)
public class LoginRequest {

    @Schema(
            description = "Correo electrónico de la cuenta",
            example = "usuario@pawmatch.com"
    )
    @Email
    @NotBlank
    private String correo;

    @Schema(
            description = "Contraseña de la cuenta",
            example = "password123"
    )
    @NotBlank
    private String contrasena;
}