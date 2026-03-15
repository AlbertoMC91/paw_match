package apirest.pawmatch.modelo.service;

import apirest.pawmatch.modelo.entities.Usuario;
import apirest.pawmatch.modelo.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    //Obtiene un usuario por su ID
    public Usuario obtenerPorId(Integer idUsuario) {
        return usuarioRepository.findById(idUsuario)
                .orElseThrow(() ->
                        new ResponseStatusException(NOT_FOUND, "Usuario no encontrado")
                );
    }

    //Obtiene un usuario por su correo (usado internamente por AuthService)
    public Usuario obtenerPorCorreo(String correo) {
        return usuarioRepository.findByCorreo(correo)
                .orElseThrow(() ->
                        new ResponseStatusException(NOT_FOUND, "Usuario no encontrado")
                );
    }

    //Lista todos los usuarios
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }
}