package apirest.pawmatch.modelo.repository;

import apirest.pawmatch.modelo.entities.Match;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MatchRepository extends JpaRepository<Match, Integer> {

    Optional<Match> findByUsuario_IdUsuarioAndMascota_IdMascota(Integer idUsuario, Integer idMascota);

    boolean existsByUsuario_IdUsuarioAndMascota_IdMascota(Integer idUsuario, Integer idMascota);

    // ✅ NUEVO: usado para permitir a PROTECTORA ver perfil de USER si existe match con SUS mascotas
    boolean existsByUsuario_IdUsuarioAndMascota_Protectora_IdProtectora(Integer idUsuario, Integer idProtectora);

    List<Match> findByUsuario_IdUsuarioOrderByFechaMatchDesc(Integer idUsuario);

    List<Match> findByMascota_Protectora_IdProtectoraOrderByFechaMatchDesc(Integer idProtectora);

    List<Match> findByMascota_Protectora_IdProtectoraAndLeidoFalseOrderByFechaMatchDesc(Integer idProtectora);

    long countByMascota_Protectora_IdProtectoraAndLeidoFalse(Integer idProtectora);

    long countByUsuario_IdUsuario(Integer idUsuario);

    List<Match> findByMascota_IdMascota(Integer idMascota);

    void deleteByMascota_IdMascota(Integer idMascota);
}
