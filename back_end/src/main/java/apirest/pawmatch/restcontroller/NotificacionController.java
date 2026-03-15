package apirest.pawmatch.restcontroller;

import apirest.pawmatch.modelo.dto.NotificacionResponseDTO;
import apirest.pawmatch.modelo.dto.NotificacionesCountDTO;
import apirest.pawmatch.modelo.service.NotificacionService;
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

@RestController
@RequestMapping("/api/notificaciones")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(
        name = "Notificaciones",
        description = "Gestión de notificaciones para usuarios y protectoras"
)
public class NotificacionController {

    private final NotificacionService notificacionService;

    //LISTAR TODAS
    @Operation(
            summary = "Listar mis notificaciones",
            description = """
                    Devuelve todas las notificaciones del usuario o protectora autenticados,
                    ordenadas por fecha.
                    """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Listado de notificaciones",
                    content = @Content(
                            schema = @Schema(implementation = NotificacionResponseDTO.class)
                    )
            ),
            @ApiResponse(responseCode = "401", description = "No autenticado", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autorizado", content = @Content)
    })
    @PreAuthorize("hasAnyRole('USER','PROTECTORA')")
    @GetMapping
    public List<NotificacionResponseDTO> listarTodas() {
        return notificacionService.listarMisNotificacionesDto();
    }

    // LISTAR NO LEÍDAS
    @Operation(
            summary = "Listar notificaciones no leídas",
            description = """
                    Devuelve solo las notificaciones que aún no han sido leídas
                    por el usuario o protectora autenticados.
                    """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Listado de notificaciones no leídas",
                    content = @Content(
                            schema = @Schema(implementation = NotificacionResponseDTO.class)
                    )
            ),
            @ApiResponse(responseCode = "401", description = "No autenticado", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autorizado", content = @Content)
    })
    @PreAuthorize("hasAnyRole('USER','PROTECTORA')")
    @GetMapping("/no-leidas")
    public List<NotificacionResponseDTO> listarNoLeidas() {
        return notificacionService.listarMisNoLeidasDto();
    }

    //CONTAR NO LEÍDAS
    @Operation(
            summary = "Contar notificaciones no leídas",
            description = """
                    Devuelve el número de notificaciones pendientes de leer
                    para el usuario o protectora autenticados.
                    """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Número de notificaciones no leídas",
                    content = @Content(
                            schema = @Schema(implementation = NotificacionesCountDTO.class)
                    )
            ),
            @ApiResponse(responseCode = "401", description = "No autenticado", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autorizado", content = @Content)
    })
    @PreAuthorize("hasAnyRole('USER','PROTECTORA')")
    @GetMapping("/count")
    public NotificacionesCountDTO contarNoLeidas() {
        return new NotificacionesCountDTO(
                notificacionService.contarMisNoLeidas()
        );
    }

    //MARCAR COMO LEÍDA
    @Operation(
            summary = "Marcar una notificación como leída",
            description = """
                    Marca una notificación concreta como leída.
                    Solo se puede marcar como leída una notificación propia.
                    """
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Notificación marcada como leída"),
            @ApiResponse(responseCode = "401", description = "No autenticado", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autorizado", content = @Content),
            @ApiResponse(responseCode = "404", description = "Notificación no encontrada", content = @Content)
    })
    @PreAuthorize("hasAnyRole('USER','PROTECTORA')")
    @PatchMapping("/{idNotificacion}/leer")
    public void marcarComoLeida(
            @Parameter(
                    description = "ID de la notificación",
                    required = true,
                    example = "15"
            )
            @PathVariable Integer idNotificacion
    ) {
        notificacionService.marcarComoLeida(idNotificacion);
    }
}