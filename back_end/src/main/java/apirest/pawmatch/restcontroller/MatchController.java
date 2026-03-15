package apirest.pawmatch.restcontroller;

import apirest.pawmatch.modelo.dto.MatchResponseDTO;
import apirest.pawmatch.modelo.service.MatchService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/matches")
@RequiredArgsConstructor
@Tag(
        name = "Matches",
        description = "Gestión de matches (USER crea match, PROTECTORA revisa y marca leídos)"
)
@SecurityRequirement(name = "bearerAuth")
public class MatchController {

    private final MatchService matchService;

    //USER crea match

    @Operation(
            summary = "Crear un match (solo USER)",
            description = """
                    Crea un match entre el usuario autenticado y una mascota.
                    - El match es unidireccional (lo crea el USER).
                    - La protectora NO tiene que aceptar nada.
                    - Si ya existe match (usuario+mascota), devuelve 409.
                    - Al crear el match, se genera notificación NUEVO_MATCH para la protectora.
                    Requiere JWT con rol USER.
                    """
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Match creado correctamente",
                    	content = @Content(schema = @Schema(implementation = MatchResponseDTO.class))),
            @ApiResponse(responseCode = "401", description = "No autenticado", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autorizado (no es USER)", content = @Content),
            @ApiResponse(responseCode = "404", description = "Usuario o mascota no encontrada", content = @Content),
            @ApiResponse(responseCode = "409", description = "Ya existe match con esta mascota", content = @Content)
    })
    @PreAuthorize("hasRole('USER')")
    @PostMapping("/{idMascota}")
    public MatchResponseDTO crear(
            @Parameter(description = "ID de la mascota con la que se quiere hacer match", required = true, example = "5")
            @PathVariable Integer idMascota
    ) {
        return matchService.crearMatch(idMascota);
    }

    //USER bandeja: mis matches

    @Operation(
            summary = "Listar mis matches (solo USER)",
            description = """
                    Devuelve la bandeja de matches del usuario autenticado,
                    ordenados por fechaMatch descendente.
                    Requiere JWT con rol USER.
                    """
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Listado devuelto correctamente",
                    content = @Content(schema = @Schema(implementation = MatchResponseDTO.class))),
            @ApiResponse(responseCode = "401", description = "No autenticado", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autorizado (no es USER)", content = @Content)
    })
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/mios")
    public List<MatchResponseDTO> misMatches() {
        return matchService.listarMisMatchesDto();
    }

    //PROTECTORA bandeja: matches recibidos

    @Operation(
            summary = "Listar matches recibidos (solo PROTECTORA)",
            description = """
                    Devuelve la bandeja de matches recibidos por la protectora autenticada,
                    es decir, matches hechos sobre sus mascotas.
                    Ordenados por fechaMatch descendente.
                    Requiere JWT con rol PROTECTORA.
                    """
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Listado devuelto correctamente",
                    content = @Content(schema = @Schema(implementation = MatchResponseDTO.class))),
            @ApiResponse(responseCode = "401", description = "No autenticado", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autorizado (no es PROTECTORA)", content = @Content)
    })
    @PreAuthorize("hasRole('PROTECTORA')")
    @GetMapping("/recibidos")
    public List<MatchResponseDTO> recibidos() {
        return matchService.listarMatchesRecibidosDto();
    }

    //PROTECTORA: matches no leídos

    @Operation(
            summary = "Listar matches no leídos (solo PROTECTORA)",
            description = """
                    Devuelve únicamente los matches no leídos de la protectora autenticada.
                    Un match es "no leído" mientras su flag leido = false.
                    Requiere JWT con rol PROTECTORA.
                    """
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Listado devuelto correctamente",
                    content = @Content(schema = @Schema(implementation = MatchResponseDTO.class))),
            @ApiResponse(responseCode = "401", description = "No autenticado", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autorizado (no es PROTECTORA)", content = @Content)
    })
    @PreAuthorize("hasRole('PROTECTORA')")
    @GetMapping("/recibidos/no-leidos")
    public List<MatchResponseDTO> noLeidos() {
        return matchService.listarNoLeidosDto();
    }

    //PROTECTORA: contador no leídos

    @Operation(
            summary = "Contar matches no leídos (solo PROTECTORA)",
            description = """
                    Devuelve el número de matches no leídos (leido = false)
                    para la protectora autenticada.
                    Requiere JWT con rol PROTECTORA.
                    """
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Contador devuelto correctamente",
                    content = @Content(schema = @Schema(implementation = Long.class))),
            @ApiResponse(responseCode = "401", description = "No autenticado", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autorizado (no es PROTECTORA)", content = @Content)
    })
    @PreAuthorize("hasRole('PROTECTORA')")
    @GetMapping("/recibidos/no-leidos/count")
    public long countNoLeidos() {
        return matchService.contarNoLeidos();
    }

    //USER: comprobar si ya tiene match con una mascota

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/check/{idMascota}")
    public Map<String, Object> check(
            @Parameter(description = "ID de la mascota", required = true, example = "5")
            @PathVariable Integer idMascota
    ) {
        return matchService.checkMatch(idMascota);
    }

    //PROTECTORA: marcar leído

    @Operation(
            summary = "Marcar un match como leído (solo PROTECTORA)",
            description = """
                    Marca un match como leído (leido = true).
                    Seguridad:
                    - Solo la protectora propietaria de la mascota del match puede marcarlo.
                    Requiere JWT con rol PROTECTORA.
                    """
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Match marcado como leído", content = @Content),
            @ApiResponse(responseCode = "401", description = "No autenticado", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autorizado (no es su match o no es PROTECTORA)", content = @Content),
            @ApiResponse(responseCode = "404", description = "Match no encontrado", content = @Content)
    })
    @PreAuthorize("hasRole('PROTECTORA')")
    @PatchMapping("/{idMatch}/leido")
    public void marcarLeido(
            @Parameter(description = "ID del match a marcar como leído", required = true, example = "12")
            @PathVariable Integer idMatch
    ) {
        matchService.marcarLeido(idMatch);
    }
}