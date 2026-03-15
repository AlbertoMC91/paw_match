package apirest.pawmatch.modelo.service;

import apirest.pawmatch.modelo.dto.PerfilUsuarioDTO;
import apirest.pawmatch.modelo.dto.PerfilUsuarioResponseDTO;
import apirest.pawmatch.modelo.entities.PerfilUsuario;
import apirest.pawmatch.modelo.entities.Usuario;
import apirest.pawmatch.modelo.repository.MatchRepository;
import apirest.pawmatch.modelo.repository.PerfilUsuarioRepository;
import apirest.pawmatch.security.AuthUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class PerfilUsuarioService {

    private final PerfilUsuarioRepository perfilUsuarioRepository;
    private final UsuarioService usuarioService;
    private final MatchRepository matchRepository;

    //JWT (USER)

    @Transactional(readOnly = true)
    public PerfilUsuarioResponseDTO obtenerMiPerfilDto() {
        Integer idUsuario = AuthUtils.idUsuario();
        if (idUsuario == null) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Solo USER");
        }
        return toDto(obtenerPorUsuario(idUsuario));
    }

    @Transactional
    public PerfilUsuarioResponseDTO crearOActualizarMiPerfilDto(PerfilUsuarioDTO dto) {
        Integer idUsuario = AuthUtils.idUsuario();
        if (idUsuario == null) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Solo USER");
        }
        return toDto(crearOActualizar(idUsuario, dto));
    }

    //CONSULTA (PROTECTORA)

    @Transactional(readOnly = true)
    public PerfilUsuarioResponseDTO obtenerPerfilUsuarioSiHayMatch(Integer idUsuarioObjetivo) {
        Integer idProtectora = AuthUtils.idProtectora();
        if (idProtectora == null) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Solo PROTECTORA");
        }

        // Regla: existe algún match entre ese usuario y alguna mascota de ESTA protectora
        boolean permitido = matchRepository
                .existsByUsuario_IdUsuarioAndMascota_Protectora_IdProtectora(idUsuarioObjetivo, idProtectora);

        if (!permitido) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No tienes match con este usuario");
        }

        return toDto(obtenerPorUsuario(idUsuarioObjetivo));
    }

    //METODOS BASE

    public PerfilUsuario obtenerPorUsuario(Integer idUsuario) {
        return perfilUsuarioRepository.findByUsuario_IdUsuario(idUsuario)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Perfil no encontrado para el usuario"));
    }

    public PerfilUsuario crearOActualizar(Integer idUsuario, PerfilUsuarioDTO dto) {
        Usuario usuario = usuarioService.obtenerPorId(idUsuario);

        PerfilUsuario perfil = perfilUsuarioRepository.findByUsuario_IdUsuario(idUsuario)
                .orElseGet(() -> {
                    PerfilUsuario nuevo = new PerfilUsuario();
                    nuevo.setUsuario(usuario);
                    return nuevo;
                });

        perfil.setTelefono(dto.getTelefono());
        perfil.setFoto(dto.getFoto());
        perfil.setBiografia(dto.getBiografia());

        return perfilUsuarioRepository.save(perfil);
    }

    private PerfilUsuarioResponseDTO toDto(PerfilUsuario p) {
        return new PerfilUsuarioResponseDTO(
                p.getIdPerfil(),
                p.getUsuario().getIdUsuario(),
                p.getUsuario().getNombre(),
                p.getTelefono(),
                p.getFoto(),
                p.getBiografia()
        );
    }
}
