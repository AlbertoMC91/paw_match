package apirest.pawmatch.modelo.repository;

import apirest.pawmatch.modelo.entities.Notificacion;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificacionRepository extends JpaRepository<Notificacion, Integer> {

    //PROTECTORA

    List<Notificacion> findByProtectora_IdProtectoraOrderByFechaDesc(Integer idProtectora);

    List<Notificacion> findByProtectora_IdProtectoraAndLeidaFalseOrderByFechaDesc(Integer idProtectora);

    long countByProtectora_IdProtectoraAndLeidaFalse(Integer idProtectora);

    //Últimas N con Pageable
    List<Notificacion> findByProtectora_IdProtectoraOrderByFechaDesc(Integer idProtectora, Pageable pageable);

    //USER
    List<Notificacion> findByUsuario_IdUsuarioOrderByFechaDesc(Integer idUsuario);

    List<Notificacion> findByUsuario_IdUsuarioAndLeidaFalseOrderByFechaDesc(Integer idUsuario);

    long countByUsuario_IdUsuarioAndLeidaFalse(Integer idUsuario);

    // Últimas N con Pageable
    List<Notificacion> findByUsuario_IdUsuarioOrderByFechaDesc(Integer idUsuario, Pageable pageable);
}