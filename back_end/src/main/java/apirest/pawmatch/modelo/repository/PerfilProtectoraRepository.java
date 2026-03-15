package apirest.pawmatch.modelo.repository;

import apirest.pawmatch.modelo.entities.PerfilProtectora;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PerfilProtectoraRepository extends JpaRepository<PerfilProtectora, Integer> {
    Optional<PerfilProtectora> findByProtectora_IdProtectora(Integer idProtectora);
}