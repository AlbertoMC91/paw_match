package apirest.pawmatch.restcontroller;

import apirest.pawmatch.modelo.dto.PerfilUsuarioDTO;
import apirest.pawmatch.modelo.dto.PerfilUsuarioResponseDTO;
import apirest.pawmatch.modelo.service.PerfilUsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/perfil-usuario")
@RequiredArgsConstructor
@Tag(name = "Perfiles - Usuario", description = "Gestión del perfil del usuario y consulta por match")
public class PerfilUsuarioController {

    private final PerfilUsuarioService perfilUsuarioService;

    // USER: ver mi perfil
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Obtener mi perfil (USER)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Perfil devuelto correctamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autorizado (no es USER)", content = @Content),
            @ApiResponse(responseCode = "404", description = "Perfil no encontrado", content = @Content)
    })
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/me")
    public PerfilUsuarioResponseDTO obtenerMiPerfil() {
        return perfilUsuarioService.obtenerMiPerfilDto();
    }

    // USER: crear/actualizar mi perfil
    @SecurityRequirement(name = "bearerAuth")
    @Operation(summary = "Crear o actualizar mi perfil (USER)")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Perfil guardado correctamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autorizado (no es USER)", content = @Content)
    })
    @PreAuthorize("hasRole('USER')")
    @PutMapping("/me")
    public PerfilUsuarioResponseDTO crearOActualizarMiPerfil(@Valid @RequestBody PerfilUsuarioDTO dto) {
        return perfilUsuarioService.crearOActualizarMiPerfilDto(dto);
    }

    // PROTECTORA: ver perfil de un usuario SI hay match
    @SecurityRequirement(name = "bearerAuth")
    @Operation(
            summary = "Obtener perfil de un usuario (solo PROTECTORA con match)",
            description = """
                    Devuelve el perfil de un usuario SOLO si existe un match entre ese usuario
                    y alguna mascota de la protectora autenticada.
                    """
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Perfil devuelto correctamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autorizado (sin match o no es PROTECTORA)", content = @Content),
            @ApiResponse(responseCode = "404", description = "Perfil no encontrado", content = @Content)
    })
    @PreAuthorize("hasRole('PROTECTORA')")
    @GetMapping("/usuario/{idUsuario}")
    public PerfilUsuarioResponseDTO obtenerPerfilUsuarioSiHayMatch(
            @Parameter(description = "ID del usuario", required = true, example = "3")
            @PathVariable Integer idUsuario
    ) {
        return perfilUsuarioService.obtenerPerfilUsuarioSiHayMatch(idUsuario);
    }
}
