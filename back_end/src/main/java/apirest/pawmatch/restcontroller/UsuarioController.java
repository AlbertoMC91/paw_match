package apirest.pawmatch.restcontroller;

import apirest.pawmatch.modelo.entities.Usuario;
import apirest.pawmatch.modelo.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
@Tag(name = "Usuarios", description = "Operaciones relacionadas con usuarios (solo lectura en backend, se crean vía /api/auth/register)")
public class UsuarioController {

    private final UsuarioService usuarioService;

    @Operation(
            summary = "Listar usuarios",
            description = "Devuelve todos los usuarios registrados."
    )
    @PreAuthorize("hasAnyRole('USER','PROTECTORA')")
    @GetMapping
    public List<Usuario> listar() {
        return usuarioService.listarTodos();
    }

    @Operation(
            summary = "Obtener usuario por ID",
            description = "Devuelve un usuario por su idUsuario."
    )
    @PreAuthorize("hasAnyRole('USER','PROTECTORA')")
    @GetMapping("/{idUsuario}")
    public Usuario obtener(
            @Parameter(description = "ID del usuario", example = "1", required = true)
            @PathVariable Integer idUsuario
    ) {
        return usuarioService.obtenerPorId(idUsuario);
    }
}