package apirest.pawmatch.modelo.dto;

import apirest.pawmatch.modelo.enums.Rol;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
@Schema(
        name = "RegisterRequest",
        description = "Datos necesarios para registrar una cuenta (usuario o protectora)"
)
public class RegisterRequest {

    @Schema(
            description = "Correo electrónico de la cuenta",
            example = "usuario@pawmatch.com"
    )
    @Email
    @NotBlank
    private String correo;

    @Schema(
            description = "Contraseña de la cuenta (mínimo 6 caracteres)",
            example = "password123"
    )
    @NotBlank
    @Size(min = 6)
    private String contrasena;

    @Schema(
            description = "Rol de la cuenta",
            example = "USER",
            allowableValues = {"USER", "PROTECTORA"}
    )
    @NotNull
    private Rol rol;

    @Schema(
            description = "Nombre del usuario o de la protectora",
            example = "Protectora Patitas Felices"
    )
    @NotBlank
    private String nombre;
}