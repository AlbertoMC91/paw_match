package apirest.pawmatch.restcontroller;

import apirest.pawmatch.modelo.dto.MeGustaResponseDTO;
import apirest.pawmatch.modelo.service.MeGustaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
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
@RequestMapping("/api/me-gusta")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(
        name = "Me gusta",
        description = "Gestión de favoritos (me gusta) de los usuarios"
)
public class MeGustaController {

    private final MeGustaService meGustaService;

    //DAR ME GUSTA
    @Operation(
            summary = "Dar me gusta a una mascota",
            description = """
                    Añade una mascota a la lista de favoritos del usuario autenticado.
                    Si ya existe el me gusta, no se duplica.
                    Requiere JWT con rol USER.
                    """
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Me gusta añadido correctamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autorizado (no es USER)", content = @Content),
            @ApiResponse(responseCode = "404", description = "Mascota no encontrada", content = @Content)
    })
    @PreAuthorize("hasRole('USER')")
    @PostMapping("/{idMascota}")
    public void darMeGusta(
            @Parameter(
                    description = "ID de la mascota",
                    required = true,
                    example = "5"
            )
            @PathVariable Integer idMascota
    ) {
        meGustaService.darMeGusta(idMascota);
    }

    //QUITAR ME GUSTA
    @Operation(
            summary = "Quitar me gusta a una mascota",
            description = """
                    Elimina una mascota de la lista de favoritos del usuario autenticado.
                    Requiere JWT con rol USER.
                    """
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Me gusta eliminado correctamente"),
            @ApiResponse(responseCode = "401", description = "No autenticado", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autorizado (no es USER)", content = @Content)
    })
    @PreAuthorize("hasRole('USER')")
    @DeleteMapping("/{idMascota}")
    public void quitarMeGusta(
            @Parameter(
                    description = "ID de la mascota",
                    required = true,
                    example = "5"
            )
            @PathVariable Integer idMascota
    ) {
        meGustaService.quitarMeGusta(idMascota);
    }

    //LISTAR FAVORITOS
    @Operation(
            summary = "Listar mis mascotas favoritas",
            description = """
                    Devuelve la lista de mascotas a las que el usuario autenticado
                    ha dado me gusta (favoritos).
                    Requiere JWT con rol USER.
                    """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Listado de favoritos devuelto correctamente",
                    content = @Content(
                            array = @ArraySchema(
                                    schema = @Schema(implementation = MeGustaResponseDTO.class)
                            )
                    )
            ),
            @ApiResponse(responseCode = "401", description = "No autenticado", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autorizado (no es USER)", content = @Content)
    })
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/mis-favoritos")
    public List<MeGustaResponseDTO> listarMisFavoritos() {
        return meGustaService.listarFavoritosDto();
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/check/{idMascota}")
    public Map<String, Boolean> check(@PathVariable Integer idMascota) {
        return meGustaService.checkLike(idMascota);
    }
}