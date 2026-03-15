package apirest.pawmatch.modelo.service;

import apirest.pawmatch.modelo.dto.MensajeResponseDTO;
import apirest.pawmatch.modelo.entities.Match;
import apirest.pawmatch.modelo.entities.Mensaje;
import apirest.pawmatch.modelo.enums.EmisorMensaje;
import apirest.pawmatch.modelo.enums.TipoNotificacion;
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
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MensajeService {

    private final MensajeRepository mensajeRepository;
    private final MatchRepository matchRepository;
    private final NotificacionService notificacionService;

    private EmisorMensaje emisorDesdeJwt() {
        if (AuthUtils.idUsuario() != null) return EmisorMensaje.USER;
        if (AuthUtils.idProtectora() != null) return EmisorMensaje.PROTECTORA;
        throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Rol no válido");
    }

    private Match matchOr404(Integer idMatch) {
        return matchRepository.findById(idMatch)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Match no encontrado"));
    }

    private void validarAccesoAlMatch(Match match) {
        Integer idUsuario = AuthUtils.idUsuario();
        Integer idProtectora = AuthUtils.idProtectora();

        if (idUsuario != null) {
            if (!match.getUsuario().getIdUsuario().equals(idUsuario)) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No puedes acceder a este chat");
            }
            return;
        }

        if (idProtectora != null) {
            Integer owner = match.getMascota().getProtectora().getIdProtectora();
            if (!owner.equals(idProtectora)) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No puedes acceder a este chat");
            }
            return;
        }

        throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No autorizado");
    }

    private MensajeResponseDTO toDto(Mensaje m) {
        return new MensajeResponseDTO(
                m.getIdMensaje(),
                m.getMatch().getIdMatch(),
                m.getEmisor(),
                m.getTexto(),
                m.getFechaEnvio(),
                m.isLeido()
        );
    }

    //Chat completo ASC + marcar leídos del otro
    @Transactional
    public List<MensajeResponseDTO> listarMensajes(Integer idMatch) {
        Match match = matchOr404(idMatch);
        validarAccesoAlMatch(match);

        EmisorMensaje miEmisor = emisorDesdeJwt();
        mensajeRepository.marcarComoLeidosDelOtro(idMatch, miEmisor);

        return mensajeRepository.findByMatch_IdMatchOrderByFechaEnvioAsc(idMatch)
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    //Últimos 50 (rápido) + marcar leídos del otro
    @Transactional
    public List<MensajeResponseDTO> listarUltimosMensajes(Integer idMatch) {
        Match match = matchOr404(idMatch);
        validarAccesoAlMatch(match);

        EmisorMensaje miEmisor = emisorDesdeJwt();
        mensajeRepository.marcarComoLeidosDelOtro(idMatch, miEmisor);

        List<Mensaje> ultimosDesc = mensajeRepository.findTop50ByMatch_IdMatchOrderByFechaEnvioDesc(idMatch);

        return ultimosDesc.stream()
                .sorted(Comparator.comparing(Mensaje::getFechaEnvio))
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    //Enviar + notificación al receptor
    @Transactional
    public MensajeResponseDTO enviarMensaje(Integer idMatch, String texto) {

        Match match = matchOr404(idMatch);
        validarAccesoAlMatch(match);

        if (texto == null || texto.trim().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El texto no puede estar vacío");
        }

        EmisorMensaje emisor = emisorDesdeJwt();

        Mensaje mensaje = new Mensaje();
        mensaje.setMatch(match);
        mensaje.setEmisor(emisor);
        mensaje.setTexto(texto.trim());
        mensaje.setFechaEnvio(LocalDateTime.now());
        mensaje.setLeido(false);

        Mensaje guardado = mensajeRepository.save(mensaje);

        if (emisor == EmisorMensaje.USER) {
            notificacionService.crearParaProtectora(
                    match.getMascota().getProtectora(),
                    TipoNotificacion.NUEVO_MENSAJE,
                    "Nuevo mensaje sobre " + match.getMascota().getNombre()
            );
        } else {
            notificacionService.crearParaUsuario(
                    match.getUsuario(),
                    TipoNotificacion.NUEVO_MENSAJE,
                    "La protectora ha respondido sobre " + match.getMascota().getNombre()
            );
        }

        return toDto(guardado);
    }
}