package apirest.pawmatch.modelo.service;

import apirest.pawmatch.modelo.dto.MeGustaResponseDTO;
import apirest.pawmatch.modelo.entities.MeGusta;
import apirest.pawmatch.modelo.entities.Mascota;
import apirest.pawmatch.modelo.entities.Usuario;
import apirest.pawmatch.modelo.repository.MeGustaRepository;
import apirest.pawmatch.modelo.repository.MascotaRepository;
import apirest.pawmatch.modelo.repository.UsuarioRepository;
import apirest.pawmatch.security.AuthUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MeGustaService {

    private final MeGustaRepository meGustaRepository;
    private final MascotaRepository mascotaRepository;
    private final UsuarioRepository usuarioRepository;

    private Integer idUsuarioFromJwt() {
        Integer idUsuario = AuthUtils.idUsuario();
        if (idUsuario == null) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Solo usuarios");
        }
        return idUsuario;
    }

    public void darMeGusta(Integer idMascota) {
        Integer idUsuario = idUsuarioFromJwt();

        if (meGustaRepository.findByUsuario_IdUsuarioAndMascota_IdMascota(idUsuario, idMascota).isPresent()) {
            return;
        }

        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));

        Mascota mascota = mascotaRepository.findById(idMascota)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Mascota no encontrada"));

        MeGusta meGusta = new MeGusta();
        meGusta.setUsuario(usuario);
        meGusta.setMascota(mascota);
        meGusta.setFecha(LocalDateTime.now());

        meGustaRepository.save(meGusta);
    }

    @Transactional(readOnly = true)
    public List<MeGustaResponseDTO> listarFavoritosDto() {
        Integer idUsuario = idUsuarioFromJwt();

        return meGustaRepository.findByUsuario_IdUsuarioOrderByFechaDesc(idUsuario)
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private MeGustaResponseDTO toDto(MeGusta mg) {
        return new MeGustaResponseDTO(
                mg.getIdMeGusta(),
                mg.getMascota().getIdMascota(),
                mg.getMascota().getNombre(),
                mg.getMascota().getFoto(),
                mg.getFecha()
        );
    }

    @Transactional
    public void quitarMeGusta(Integer idMascota) {
        Integer idUsuario = idUsuarioFromJwt();
        meGustaRepository.deleteByUsuario_IdUsuarioAndMascota_IdMascota(idUsuario, idMascota);
    }

    public Map<String, Boolean> checkLike(Integer idMascota) {
        Integer idUsuario = idUsuarioFromJwt();
        boolean liked = meGustaRepository.existsByUsuario_IdUsuarioAndMascota_IdMascota(idUsuario, idMascota);
        return Map.of("liked", liked);
    }
}