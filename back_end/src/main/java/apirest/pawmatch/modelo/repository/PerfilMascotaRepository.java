package apirest.pawmatch.modelo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import apirest.pawmatch.modelo.entities.PerfilMascota;

import java.util.Optional;

public interface PerfilMascotaRepository extends JpaRepository<PerfilMascota, Integer> {
    Optional<PerfilMascota> findByMascota_IdMascota(Integer idMascota);

    void deleteByMascota_IdMascota(Integer idMascota);
}