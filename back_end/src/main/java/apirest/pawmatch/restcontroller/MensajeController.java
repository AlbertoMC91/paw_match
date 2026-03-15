package apirest.pawmatch.restcontroller;

import apirest.pawmatch.modelo.dto.EnviarMensajeDTO;
import apirest.pawmatch.modelo.dto.MensajeResponseDTO;
import apirest.pawmatch.modelo.service.MensajeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matches")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(
        name = "Mensajes",
        description = "Chat entre USER y PROTECTORA. Solo se permite si existe Match y el usuario/protectora pertenece a ese match."
)
public class MensajeController {

    private final MensajeService mensajeService;

    @Operation(
            summary = "Listar mensajes de un match",
            description = """
                    Devuelve el historial completo de mensajes de un match (ordenados por fecha asc).
                    Requiere JWT (USER o PROTECTORA) y que el solicitante pertenezca al match.
                    """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Mensajes devueltos correctamente",
                    content = @Content(schema = @Schema(implementation = MensajeResponseDTO.class))
            ),
            @ApiResponse(responseCode = "401", description = "No autenticado (token ausente o inválido)", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autorizado (no pertenece al match)", content = @Content),
            @ApiResponse(responseCode = "404", description = "Match no encontrado", content = @Content)
    })
    @PreAuthorize("hasAnyRole('USER','PROTECTORA')")
    @GetMapping("/{idMatch}/mensajes")
    public List<MensajeResponseDTO> listarMensajes(
            @Parameter(
                    description = "ID del match",
                    required = true,
                    example = "12",
                    in = ParameterIn.PATH
            )
            @PathVariable Integer idMatch
    ) {
        return mensajeService.listarMensajes(idMatch);
    }

    @Operation(
            summary = "Listar últimos mensajes de un match",
            description = """
                    Devuelve los últimos mensajes del match (según la lógica definida en el service).
                    Requiere JWT (USER o PROTECTORA) y que el solicitante pertenezca al match.
                    """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Últimos mensajes devueltos correctamente",
                    content = @Content(schema = @Schema(implementation = MensajeResponseDTO.class))
            ),
            @ApiResponse(responseCode = "401", description = "No autenticado (token ausente o inválido)", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autorizado (no pertenece al match)", content = @Content),
            @ApiResponse(responseCode = "404", description = "Match no encontrado", content = @Content)
    })
    @PreAuthorize("hasAnyRole('USER','PROTECTORA')")
    @GetMapping("/{idMatch}/mensajes/ultimos")
    public List<MensajeResponseDTO> listarUltimos(
            @Parameter(
                    description = "ID del match",
                    required = true,
                    example = "12",
                    in = ParameterIn.PATH
            )
            @PathVariable Integer idMatch
    ) {
        return mensajeService.listarUltimosMensajes(idMatch);
    }

    @Operation(
            summary = "Enviar mensaje en un match",
            description = """
                    Envía un mensaje dentro de un match.
                    El emisor NO se envía en el body: se deduce automáticamente del JWT.
                    Requiere JWT (USER o PROTECTORA) y que el solicitante pertenezca al match.
                    """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Mensaje enviado correctamente",
                    content = @Content(schema = @Schema(implementation = MensajeResponseDTO.class))
            ),
            @ApiResponse(responseCode = "400", description = "Body inválido (texto vacío, etc.)", content = @Content),
            @ApiResponse(responseCode = "401", description = "No autenticado (token ausente o inválido)", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autorizado (no pertenece al match)", content = @Content),
            @ApiResponse(responseCode = "404", description = "Match no encontrado", content = @Content)
    })
    @PreAuthorize("hasAnyRole('USER','PROTECTORA')")
    @PostMapping("/{idMatch}/mensajes")
    public MensajeResponseDTO enviarMensaje(
            @Parameter(
                    description = "ID del match",
                    required = true,
                    example = "12",
                    in = ParameterIn.PATH
            )
            @PathVariable Integer idMatch,
            @Valid @RequestBody EnviarMensajeDTO dto
    ) {
        return mensajeService.enviarMensaje(idMatch, dto.getTexto());
    }
}