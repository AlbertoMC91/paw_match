package apirest.pawmatch.modelo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import apirest.pawmatch.modelo.entities.MeGusta;

import java.util.List;
import java.util.Optional;

public interface MeGustaRepository extends JpaRepository<MeGusta, Integer> {

    Optional<MeGusta> findByUsuario_IdUsuarioAndMascota_IdMascota(Integer idUsuario, Integer idMascota);

    boolean existsByUsuario_IdUsuarioAndMascota_IdMascota(Integer idUsuario, Integer idMascota);

    List<MeGusta> findByUsuario_IdUsuarioOrderByFechaDesc(Integer idUsuario);

    long countByUsuario_IdUsuario(Integer idUsuario);

    void deleteByUsuario_IdUsuarioAndMascota_IdMascota(Integer idUsuario, Integer idMascota);

    void deleteByMascota_IdMascota(Integer idMascota);
}