package apirest.pawmatch.restcontroller;

import apirest.pawmatch.modelo.dto.AuthResponse;
import apirest.pawmatch.modelo.dto.LoginRequest;
import apirest.pawmatch.modelo.dto.RegisterRequest;
import apirest.pawmatch.modelo.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(
        name = "Autenticación",
        description = "Registro y login de usuarios y protectoras. Devuelve JWT para autenticación."
)
public class AuthController {

    private final AuthService authService;

    @Operation(
            summary = "Registro de cuenta",
            description = """
                    Registra una nueva cuenta en PawMatch.
                    
                    Según el rol indicado se creará:
                    - USER → cuenta de usuario final
                    - PROTECTORA → cuenta de protectora
                    
                    Devuelve un JWT válido que debe usarse en peticiones protegidas.
                    
                    El token incluye, según el rol:
                    - idUsuario (si USER)
                    - idProtectora (si PROTECTORA)
                    """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Registro realizado correctamente",
                    content = @Content(
                            schema = @Schema(implementation = AuthResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Datos inválidos (validaciones)",
                    content = @Content
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "El correo ya está registrado",
                    content = @Content
            )
    })
    @PostMapping("/register")
    public AuthResponse register(
            @Valid
            @RequestBody
            @Schema(
                    description = "Datos necesarios para el registro",
                    implementation = RegisterRequest.class
            )
            RegisterRequest req
    ) {
        return authService.register(req);
    }

    @Operation(
            summary = "Login",
            description = """
                    Autenticación de usuario o protectora.
                    
                    Si las credenciales son correctas, devuelve un JWT.
                    
                    El token debe enviarse en el header:
                    Authorization: Bearer {token}
                    """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Login correcto",
                    content = @Content(
                            schema = @Schema(implementation = AuthResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Credenciales incorrectas",
                    content = @Content
            )
    })
    @PostMapping("/login")
    public AuthResponse login(
            @Valid
            @RequestBody
            @Schema(
                    description = "Credenciales de acceso",
                    implementation = LoginRequest.class
            )
            LoginRequest req
    ) {
        return authService.login(req);
    }
}