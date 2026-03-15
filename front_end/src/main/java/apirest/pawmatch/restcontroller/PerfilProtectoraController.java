package apirest.pawmatch.restcontroller;

import apirest.pawmatch.modelo.dto.PerfilProtectoraDTO;
import apirest.pawmatch.modelo.entities.PerfilProtectora;
import apirest.pawmatch.modelo.service.PerfilProtectoraService;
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
@RequestMapping("/api/perfil-protectora")
@RequiredArgsConstructor
@Tag(name = "Perfiles - Protectora", description = "Gestión y consulta de perfiles de protectoras")
public class PerfilProtectoraController {

    private final PerfilProtectoraService perfilProtectoraService;

    //PROTECTORA: ver mi perfil
    @SecurityRequirement(name = "bearerAuth")
    @Operation(
            summary = "Obtener mi perfil (PROTECTORA)",
            description = "Devuelve el perfil de la protectora autenticada."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Perfil devuelto correctamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autorizado (no es PROTECTORA)", content = @Content),
            @ApiResponse(responseCode = "404", description = "Perfil no encontrado", content = @Content)
    })
    @PreAuthorize("hasRole('PROTECTORA')")
    @GetMapping("/me")
    public PerfilProtectora obtenerMiPerfil() {
        return perfilProtectoraService.obtenerMiPerfil();
    }

    //PROTECTORA: crear/actualizar mi perfil
    @SecurityRequirement(name = "bearerAuth")
    @Operation(
            summary = "Crear o actualizar mi perfil (PROTECTORA)",
            description = "Crea el perfil si no existe y lo actualiza si ya existe."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Perfil guardado correctamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autorizado (no es PROTECTORA)", content = @Content)
    })
    @PreAuthorize("hasRole('PROTECTORA')")
    @PutMapping("/me")
    public PerfilProtectora crearOActualizarMiPerfil(@Valid @RequestBody PerfilProtectoraDTO dto) {
        return perfilProtectoraService.crearOActualizarMiPerfil(dto);
    }

    //PUBLICO / USER: ver perfil de protectora por id
    @Operation(
            summary = "Obtener perfil de una protectora por ID",
            description = """
                    Endpoint público (recomendado).
                    Útil para que un usuario vea información de la protectora que publica una mascota.
                    """
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Perfil devuelto correctamente"),
            @ApiResponse(responseCode = "404", description = "Perfil no encontrado", content = @Content)
    })
    @GetMapping("/{idProtectora}")
    public PerfilProtectora obtenerPerfilProtectora(
            @Parameter(description = "ID de la protectora", required = true, example = "10")
            @PathVariable Integer idProtectora
    ) {
        return perfilProtectoraService.obtenerPerfilProtectoraPublico(idProtectora);
    }
}