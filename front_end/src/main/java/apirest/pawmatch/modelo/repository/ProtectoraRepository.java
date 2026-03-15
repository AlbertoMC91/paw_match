package apirest.pawmatch.modelo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import apirest.pawmatch.modelo.entities.Protectora;

import java.util.Optional;

public interface ProtectoraRepository extends JpaRepository<Protectora, Integer> {

    Optional<Protectora> findByCorreo(String correo);

    boolean existsByCorreo(String correo);
}