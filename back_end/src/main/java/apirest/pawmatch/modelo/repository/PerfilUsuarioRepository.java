package apirest.pawmatch.modelo.repository;

import apirest.pawmatch.modelo.entities.PerfilUsuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PerfilUsuarioRepository extends JpaRepository<PerfilUsuario, Integer> {
    Optional<PerfilUsuario> findByUsuario_IdUsuario(Integer idUsuario);
}