package apirest.pawmatch.modelo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import apirest.pawmatch.modelo.entities.Usuario;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    Optional<Usuario> findByCorreo(String correo);

    boolean existsByCorreo(String correo);
}