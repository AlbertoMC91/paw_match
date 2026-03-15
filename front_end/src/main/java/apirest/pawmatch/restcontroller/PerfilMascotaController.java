package apirest.pawmatch.restcontroller;

import apirest.pawmatch.modelo.dto.PerfilMascotaDTO;
import apirest.pawmatch.modelo.dto.PerfilMascotaResponseDTO;
import apirest.pawmatch.modelo.service.PerfilMascotaService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/perfil-mascota")
@RequiredArgsConstructor
public class PerfilMascotaController {

    private final PerfilMascotaService perfilMascotaService;

    //Público: ver perfil de una mascota
    @GetMapping("/mascota/{idMascota}")
    public PerfilMascotaResponseDTO obtener(@PathVariable Integer idMascota) {
        return perfilMascotaService.obtenerPorMascota(idMascota);
    }

    //Solo PROTECTORA: crear/actualizar perfil de una mascota (solo si es suya)
    @PreAuthorize("hasRole('PROTECTORA')")
    @PutMapping("/mascota/{idMascota}")
    public PerfilMascotaResponseDTO crearOActualizar(
            @PathVariable Integer idMascota,
            @RequestBody PerfilMascotaDTO dto
    ) {
        return perfilMascotaService.crearOActualizar(idMascota, dto);
    }
}