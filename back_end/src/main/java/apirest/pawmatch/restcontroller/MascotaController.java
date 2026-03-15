package apirest.pawmatch.restcontroller;

import apirest.pawmatch.modelo.dto.MascotaCreateRequest;
import apirest.pawmatch.modelo.dto.MascotaDTO;
import apirest.pawmatch.modelo.dto.MascotaResponseDTO;
import apirest.pawmatch.modelo.entities.Mascota;
import apirest.pawmatch.modelo.enums.TamanoMascota;
import apirest.pawmatch.modelo.service.MascotaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.ArraySchema;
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
@RequestMapping("/api/mascotas")
@RequiredArgsConstructor
@Tag(
        name = "Mascotas",
        description = "Endpoints públicos y privados para listar, buscar y gestionar mascotas"
)
public class MascotaController {

    private final MascotaService mascotaService;


    // PUBLICO

    @Operation(
            summary = "Listar todas las mascotas",
            description = "Endpoint público. Devuelve todas las mascotas publicadas por las protectoras."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Listado de mascotas devuelto correctamente",
                    content = @Content(
                            array = @ArraySchema(schema = @Schema(implementation = MascotaResponseDTO.class))
                    )
            )
    })
    @GetMapping
    public List<MascotaResponseDTO> listarTodas(
            @RequestParam(required = false) String especie,
            @RequestParam(required = false) TamanoMascota tamano
    ) {
        return mascotaService.listarFiltradasDto(especie, tamano);
    }

    @Operation(
            summary = "Obtener una mascota por ID",
            description = "Endpoint público. Devuelve la mascota si existe."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Mascota encontrada",
                    content = @Content(schema = @Schema(implementation = MascotaResponseDTO.class))
            ),
            @ApiResponse(responseCode = "404", description = "Mascota no encontrada", content = @Content)
    })
    @GetMapping("/{id}")
    public MascotaResponseDTO obtenerPorId(
            @Parameter(description = "ID de la mascota", required = true, example = "1")
            @PathVariable Integer id
    ) {
        return mascotaService.obtenerPorIdDto(id);
    }

    @Operation(
            summary = "Listar mascotas por protectora",
            description = "Endpoint público. Devuelve las mascotas publicadas por una protectora concreta."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Listado devuelto correctamente",
                    content = @Content(
                            array = @ArraySchema(schema = @Schema(implementation = MascotaResponseDTO.class))
                    )
            )
    })
    @GetMapping("/protectora/{idProtectora}")
    public List<MascotaResponseDTO> listarPorProtectora(
            @Parameter(description = "ID de la protectora", required = true, example = "10")
            @PathVariable Integer idProtectora
    ) {
        return mascotaService.listarPorProtectoraDto(idProtectora);
    }

    @Operation(
            summary = "Buscar mascotas cercanas",
            description = """
                    Endpoint público.
                    Devuelve mascotas cercanas a unas coordenadas dentro de un radio en km.
                    Nota: actualmente la búsqueda se hace en memoria (Haversine) sobre todas las mascotas.
                    """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Búsqueda realizada correctamente",
                    content = @Content(
                            array = @ArraySchema(schema = @Schema(implementation = MascotaResponseDTO.class))
                    )
            )
    })
    @GetMapping("/cerca")
    public List<MascotaResponseDTO> buscarCercanas(
            @Parameter(
                    description = "Latitud de referencia",
                    required = true,
                    example = "40.4168",
                    in = ParameterIn.QUERY
            )
            @RequestParam double lat,

            @Parameter(
                    description = "Longitud de referencia",
                    required = true,
                    example = "-3.7038",
                    in = ParameterIn.QUERY
            )
            @RequestParam double lon,

            @Parameter(
                    description = "Radio en kilómetros",
                    required = true,
                    example = "10",
                    in = ParameterIn.QUERY
            )
            @RequestParam double radioKm
    ) {
        return mascotaService.buscarCercanasDto(lat, lon, radioKm);
    }


    // SOLO PROTECTORA
    
    @SecurityRequirement(name = "bearerAuth")
    @Operation(
            summary = "Crear una mascota (solo PROTECTORA)",
            description = """
                    Requiere JWT con rol PROTECTORA.
                    La protectora se deduce del token (NO se envía idProtectora en el body).
                    """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Mascota creada correctamente",
                    content = @Content(schema = @Schema(implementation = MascotaResponseDTO.class))
            ),
            @ApiResponse(responseCode = "400", description = "Body inválido (validaciones)", content = @Content),
            @ApiResponse(responseCode = "401", description = "No autenticado (falta o token inválido)", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autorizado (no es PROTECTORA)", content = @Content)
    })
    @PreAuthorize("hasRole('PROTECTORA')")
    @PostMapping
    public MascotaResponseDTO crear(@Valid @RequestBody MascotaCreateRequest req) {
        Mascota creada = mascotaService.crearMascota(req);
        return mascotaService.obtenerPorIdDto(creada.getIdMascota());
    }

    @SecurityRequirement(name = "bearerAuth")
    @Operation(
            summary = "Actualizar una mascota (solo PROTECTORA)",
            description = """
                    Requiere JWT con rol PROTECTORA.
                    Solo permite modificar mascotas que pertenezcan a esa protectora (validación por token).
                    Nota: si el DTO incluye idProtectora, se ignora (la protectora sale del JWT).
                    """
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Mascota actualizada correctamente",
                    content = @Content(schema = @Schema(implementation = MascotaResponseDTO.class))
            ),
            @ApiResponse(responseCode = "401", description = "No autenticado (falta o token inválido)", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autorizado (no es su mascota o no es PROTECTORA)", content = @Content),
            @ApiResponse(responseCode = "404", description = "Mascota no encontrada", content = @Content)
    })
    @PreAuthorize("hasRole('PROTECTORA')")
    @PutMapping("/{id}")
    public MascotaResponseDTO actualizar(
            @Parameter(description = "ID de la mascota a actualizar", required = true, example = "1")
            @PathVariable Integer id,
            @RequestBody MascotaDTO dto
    ) {
        Mascota actualizada = mascotaService.actualizarMascota(id, dto);
        return mascotaService.obtenerPorIdDto(actualizada.getIdMascota());
    }

    @SecurityRequirement(name = "bearerAuth")
    @Operation(
            summary = "Eliminar una mascota (solo PROTECTORA)",
            description = """
                    Requiere JWT con rol PROTECTORA.
                    Solo permite eliminar mascotas que pertenezcan a esa protectora (validación por token).
                    """
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Mascota eliminada correctamente", content = @Content),
            @ApiResponse(responseCode = "401", description = "No autenticado (falta o token inválido)", content = @Content),
            @ApiResponse(responseCode = "403", description = "No autorizado (no es su mascota o no es PROTECTORA)", content = @Content),
            @ApiResponse(responseCode = "404", description = "Mascota no encontrada", content = @Content)
    })
    @PreAuthorize("hasRole('PROTECTORA')")
    @DeleteMapping("/{id}")
    public void eliminar(
            @Parameter(description = "ID de la mascota a eliminar", required = true, example = "1")
            @PathVariable Integer id
    ) {
        mascotaService.eliminarMascota(id);
    }
}