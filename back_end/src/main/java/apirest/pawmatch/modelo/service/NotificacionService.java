package apirest.pawmatch.modelo.service;

import apirest.pawmatch.modelo.dto.NotificacionResponseDTO;
import apirest.pawmatch.modelo.entities.Notificacion;
import apirest.pawmatch.modelo.entities.Protectora;
import apirest.pawmatch.modelo.entities.Usuario;
import apirest.pawmatch.modelo.enums.TipoNotificacion;
import apirest.pawmatch.modelo.repository.NotificacionRepository;
import apirest.pawmatch.security.AuthUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificacionService {

    private final NotificacionRepository notificacionRepository;

    //JWT

    private Integer idUsuarioOrNull() {
        return AuthUtils.idUsuario();
    }

    private Integer idProtectoraOrNull() {
        return AuthUtils.idProtectora();
    }

    private void validarMensaje(TipoNotificacion tipo, String mensaje) {
        if (tipo == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Tipo de notificación requerido");
        }
        if (mensaje == null || mensaje.trim().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Mensaje requerido");
        }
    }

    private NotificacionResponseDTO toDto(Notificacion n) {
        return new NotificacionResponseDTO(
                n.getIdNotificacion(),
                n.getTipo(),
                n.getMensaje(),
                n.isLeida(),
                n.getFecha()
        );
    }

    //Creación (bidireccional)

    @Transactional
    public Notificacion crearParaProtectora(Protectora protectora, TipoNotificacion tipo, String mensaje) {
        if (protectora == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Protectora requerida");
        }
        validarMensaje(tipo, mensaje);

        Notificacion n = new Notificacion();
        n.setProtectora(protectora);
        n.setUsuario(null);
        n.setTipo(tipo);
        n.setMensaje(mensaje.trim());
        n.setLeida(false);
        n.setFecha(LocalDateTime.now());

        return notificacionRepository.save(n);
    }

    @Transactional
    public Notificacion crearParaUsuario(Usuario usuario, TipoNotificacion tipo, String mensaje) {
        if (usuario == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Usuario requerido");
        }
        validarMensaje(tipo, mensaje);

        Notificacion n = new Notificacion();
        n.setUsuario(usuario);
        n.setProtectora(null);
        n.setTipo(tipo);
        n.setMensaje(mensaje.trim());
        n.setLeida(false);
        n.setFecha(LocalDateTime.now());

        return notificacionRepository.save(n);
    }

    //Lectura (DTO)

    @Transactional(readOnly = true)
    public List<NotificacionResponseDTO> listarMisNotificacionesDto() {
        Integer idProtectora = idProtectoraOrNull();
        Integer idUsuario = idUsuarioOrNull();

        if (idProtectora != null) {
            return notificacionRepository.findByProtectora_IdProtectoraOrderByFechaDesc(idProtectora)
                    .stream()
                    .map(this::toDto)
                    .toList();
        }

        if (idUsuario != null) {
            return notificacionRepository.findByUsuario_IdUsuarioOrderByFechaDesc(idUsuario)
                    .stream()
                    .map(this::toDto)
                    .toList();
        }

        throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No autorizado");
    }

    @Transactional(readOnly = true)
    public List<NotificacionResponseDTO> listarMisNoLeidasDto() {
        Integer idProtectora = idProtectoraOrNull();
        Integer idUsuario = idUsuarioOrNull();

        if (idProtectora != null) {
            return notificacionRepository.findByProtectora_IdProtectoraAndLeidaFalseOrderByFechaDesc(idProtectora)
                    .stream()
                    .map(this::toDto)
                    .toList();
        }

        if (idUsuario != null) {
            return notificacionRepository.findByUsuario_IdUsuarioAndLeidaFalseOrderByFechaDesc(idUsuario)
                    .stream()
                    .map(this::toDto)
                    .toList();
        }

        throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No autorizado");
    }

    @Transactional(readOnly = true)
    public long contarMisNoLeidas() {
        Integer idProtectora = idProtectoraOrNull();
        Integer idUsuario = idUsuarioOrNull();

        if (idProtectora != null) {
            return notificacionRepository.countByProtectora_IdProtectoraAndLeidaFalse(idProtectora);
        }
        if (idUsuario != null) {
            return notificacionRepository.countByUsuario_IdUsuarioAndLeidaFalse(idUsuario);
        }

        throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No autorizado");
    }

    //Estado

    @Transactional
    public void marcarComoLeida(Integer idNotificacion) {
        Integer idProtectora = idProtectoraOrNull();
        Integer idUsuario = idUsuarioOrNull();

        if (idProtectora == null && idUsuario == null) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No autorizado");
        }

        Notificacion n = notificacionRepository.findById(idNotificacion)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Notificación no encontrada"));

        //Seguridad: solo el owner puede marcar como leída
        if (idProtectora != null) {
            if (n.getProtectora() == null || !n.getProtectora().getIdProtectora().equals(idProtectora)) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No es tu notificación");
            }
        } else {
            if (n.getUsuario() == null || !n.getUsuario().getIdUsuario().equals(idUsuario)) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No es tu notificación");
            }
        }

        if (n.isLeida()) return;

        n.setLeida(true);
        notificacionRepository.save(n);
    }
}