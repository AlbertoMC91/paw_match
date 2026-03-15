package apirest.pawmatch.restcontroller;

import apirest.pawmatch.modelo.entities.Protectora;
import apirest.pawmatch.modelo.service.ProtectoraService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/protectoras")
@RequiredArgsConstructor
public class ProtectoraController {

    private final ProtectoraService protectoraService;

    /**
     * Lista todas las protectoras (público o debug).
     * Si quieres, luego lo limitamos por rol.
     */
    @GetMapping
    public List<Protectora> listar() {
        return protectoraService.listarTodas();
    }

    /**
     * Obtiene una protectora por ID (público o debug).
     */
    @GetMapping("/{idProtectora}")
    public Protectora obtener(@PathVariable Integer idProtectora) {
        return protectoraService.obtenerPorId(idProtectora);
    }

    // NO HAY POST /api/protectoras
    // La creación de protectora se hace en AuthService.register()
    // creando Cuenta + Protectora de forma coherente.
}