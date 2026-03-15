package apirest.pawmatch.modelo.service;

import apirest.pawmatch.modelo.dto.MatchInboxDTO;
import apirest.pawmatch.modelo.entities.Match;
import apirest.pawmatch.modelo.entities.Mensaje;
import apirest.pawmatch.modelo.enums.EmisorMensaje;
import apirest.pawmatch.modelo.repository.MatchRepository;
import apirest.pawmatch.modelo.repository.MensajeRepository;
import apirest.pawmatch.security.AuthUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final MatchRepository matchRepository;
    private final MensajeRepository mensajeRepository;

    private boolean soyUser() {
        return AuthUtils.idUsuario() != null;
    }

    private boolean soyProtectora() {
        return AuthUtils.idProtectora() != null;
    }

    private EmisorMensaje miEmisor() {
        if (soyUser()) return EmisorMensaje.USER;
        if (soyProtectora()) return EmisorMensaje.PROTECTORA;
        throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No autorizado");
    }

    private EmisorMensaje emisorDelOtro() {
        EmisorMensaje me = miEmisor();
        return (me == EmisorMensaje.USER) ? EmisorMensaje.PROTECTORA : EmisorMensaje.USER;
    }

    private List<Match> misMatches() {
        if (soyUser()) {
            return matchRepository.findByUsuario_IdUsuarioOrderByFechaMatchDesc(AuthUtils.idUsuario());
        }
        if (soyProtectora()) {
            return matchRepository.findByMascota_Protectora_IdProtectoraOrderByFechaMatchDesc(AuthUtils.idProtectora());
        }
        throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No autorizado");
    }

    @Transactional(readOnly = true)
    public List<MatchInboxDTO> inbox() {
        EmisorMensaje otro = emisorDelOtro();

        return misMatches().stream()
                .map(match -> {
                    Optional<Mensaje> ultimoOpt = mensajeRepository.findTop1ByMatch_IdMatchOrderByFechaEnvioDesc(match.getIdMatch());
                    long noLeidos = mensajeRepository.countByMatch_IdMatchAndLeidoFalseAndEmisor(match.getIdMatch(), otro);

                    String ultimoTexto = ultimoOpt.map(Mensaje::getTexto).orElse(null);
                    LocalDateTime ultimaFecha = ultimoOpt.map(Mensaje::getFechaEnvio).orElse(null);

                    return new MatchInboxDTO(
                            match.getIdMatch(),
                            match.getFechaMatch(),
                            match.getMascota().getIdMascota(),
                            match.getMascota().getNombre(),
                            match.getMascota().getFoto(),
                            match.getUsuario().getIdUsuario(),
                            match.getUsuario().getNombre(),
                            ultimoTexto,
                            ultimaFecha,
                            noLeidos
                    );
                })
                //Orden por actividad: si hay último mensaje, ordena por su fecha, si no, por fechaMatch
                .sorted(Comparator.comparing(
                        (MatchInboxDTO dto) -> dto.getUltimaFecha() != null ? dto.getUltimaFecha() : dto.getFechaMatch()
                ).reversed())
                .collect(Collectors.toList());
    }
}