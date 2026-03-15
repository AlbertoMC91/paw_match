package apirest.pawmatch.modelo.service;

import apirest.pawmatch.modelo.dto.MatchResponseDTO;
import apirest.pawmatch.modelo.entities.Match;
import apirest.pawmatch.modelo.entities.Mascota;
import apirest.pawmatch.modelo.entities.Protectora;
import apirest.pawmatch.modelo.entities.Usuario;
import apirest.pawmatch.modelo.enums.TipoNotificacion;
import apirest.pawmatch.modelo.repository.MatchRepository;
import apirest.pawmatch.modelo.repository.MascotaRepository;
import apirest.pawmatch.modelo.repository.UsuarioRepository;
import apirest.pawmatch.security.AuthUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MatchService {

    private final MatchRepository matchRepository;
    private final UsuarioRepository usuarioRepository;
    private final MascotaRepository mascotaRepository;
    private final NotificacionService notificacionService;

    private Integer idUsuarioFromJwt() {
        Integer idUsuario = AuthUtils.idUsuario();
        if (idUsuario == null) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Solo USER");
        }
        return idUsuario;
    }

    private Integer idProtectoraFromJwt() {
        Integer idProtectora = AuthUtils.idProtectora();
        if (idProtectora == null) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Solo PROTECTORA");
        }
        return idProtectora;
    }

    private MatchResponseDTO toDto(Match m) {
        return new MatchResponseDTO(
                m.getIdMatch(),
                m.getFechaMatch(),
                m.isLeido(),
                m.getMascota().getIdMascota(),
                m.getMascota().getNombre(),
                m.getMascota().getFoto(),
                m.getUsuario().getIdUsuario(),
                m.getUsuario().getNombre(),
                m.getUsuario().getCorreo()
        );
    }

    //USER crea match (unidireccional)
    @Transactional
    public MatchResponseDTO crearMatch(Integer idMascota) {
        Integer idUsuario = idUsuarioFromJwt();

        if (idMascota == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "idMascota es requerido");
        }

        if (matchRepository.existsByUsuario_IdUsuarioAndMascota_IdMascota(idUsuario, idMascota)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe match con esta mascota");
        }

        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));

        Mascota mascota = mascotaRepository.findById(idMascota)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Mascota no encontrada"));

        Protectora protectora = mascota.getProtectora();
        if (protectora == null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "La mascota no tiene protectora asociada");
        }

        Match match = new Match();
        match.setUsuario(usuario);
        match.setMascota(mascota);
        match.setFechaMatch(LocalDateTime.now());
        match.setLeido(false);

        Match guardado = matchRepository.save(match);

        String msg = "Nuevo match: " + usuario.getNombre() + " ha hecho match con " + mascota.getNombre();
        notificacionService.crearParaProtectora(protectora, TipoNotificacion.NUEVO_MATCH, msg);

        return toDto(guardado);
    }

    //USER: ver mis matches
    @Transactional(readOnly = true)
    public List<MatchResponseDTO> listarMisMatchesDto() {
        Integer idUsuario = idUsuarioFromJwt();

        return matchRepository.findByUsuario_IdUsuarioOrderByFechaMatchDesc(idUsuario)
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    //PROTECTORA: ver matches recibidos
    @Transactional(readOnly = true)
    public List<MatchResponseDTO> listarMatchesRecibidosDto() {
        Integer idProtectora = idProtectoraFromJwt();

        return matchRepository.findByMascota_Protectora_IdProtectoraOrderByFechaMatchDesc(idProtectora)
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    //PROTECTORA: ver no leídos
    @Transactional(readOnly = true)
    public List<MatchResponseDTO> listarNoLeidosDto() {
        Integer idProtectora = idProtectoraFromJwt();

        return matchRepository.findByMascota_Protectora_IdProtectoraAndLeidoFalseOrderByFechaMatchDesc(idProtectora)
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    //PROTECTORA: contador no leídos
    @Transactional(readOnly = true)
    public long contarNoLeidos() {
        Integer idProtectora = idProtectoraFromJwt();
        return matchRepository.countByMascota_Protectora_IdProtectoraAndLeidoFalse(idProtectora);
    }

    //USER: comprobar si ya hay match con una mascota
    public Map<String, Object> checkMatch(Integer idMascota) {
        Integer idUsuario = idUsuarioFromJwt();
        boolean matched = matchRepository.existsByUsuario_IdUsuarioAndMascota_IdMascota(idUsuario, idMascota);
        Map<String, Object> result = new HashMap<>();
        result.put("matched", matched);
        if (matched) {
            Optional<Match> m = matchRepository.findByUsuario_IdUsuarioAndMascota_IdMascota(idUsuario, idMascota);
            result.put("idMatch", m.map(Match::getIdMatch).orElse(null));
        } else {
            result.put("idMatch", null);
        }
        return result;
    }

    //PROTECTORA: marcar leído (solo si es su match)
    @Transactional
    public void marcarLeido(Integer idMatch) {
        Integer idProtectora = idProtectoraFromJwt();

        if (idMatch == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "idMatch es requerido");
        }

        Match match = matchRepository.findById(idMatch)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Match no encontrado"));

        Integer owner = match.getMascota().getProtectora().getIdProtectora();
        if (!owner.equals(idProtectora)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No puedes modificar este match");
        }

        if (!match.isLeido()) {
            match.setLeido(true);
            matchRepository.save(match);
        }
    }
}